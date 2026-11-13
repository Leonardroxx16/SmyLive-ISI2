package pe.com.smylive.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Adapta los parámetros HTTP a los Beans del diseño y vuelve a la JSP permitida.
 * El enlace conserva el estado de la solicitud. Las operaciones de negocio se
 * habilitan cuando se definen sus contratos de persistencia e integración.
 */
public final class VistasHttp {
    private static final String PAQUETE_BEAN = "pe.com.smylive.bean.";
    private static final Map<Clave, Pantalla> PANTALLAS = cargarPantallas();

    private VistasHttp() {
    }

    public static void mostrar(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setHeader("Cache-Control", "no-store");
        String ruta = request.getServletPath();
        String origen = request.getParameter("_pantalla");
        String accion = request.getParameter("_accion");
        if (origen == null || accion == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Falta la pantalla o la acción del formulario.");
            return;
        }
        Pantalla pantalla = PANTALLAS.get(new Clave(ruta, origen, accion, request.getMethod()));
        if (pantalla == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "La acción no corresponde a la pantalla.");
            return;
        }
        try {
            vincular(request, pantalla.campos());
        } catch (NumberFormatException | DateTimeParseException e) {
            request.setAttribute("mensajeVista", "Revisa el formato de los datos ingresados.");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            forward(request, response, origen);
            return;
        } catch (ReflectiveOperationException e) {
            throw new ServletException("El formulario contiene una propiedad Java inválida.", e);
        }

        boolean previsualizacion = !pantalla.destino().isEmpty();
        String mensaje = previsualizacion
                ? "Vista previa del formulario. Los datos aún no se han guardado."
                : "La acción llegó al controlador. La operación de negocio aún no está disponible.";
        request.setAttribute("mensajeVista", mensaje);
        response.setStatus(previsualizacion ? HttpServletResponse.SC_OK : HttpServletResponse.SC_NOT_IMPLEMENTED);
        forward(request, response, previsualizacion ? pantalla.destino() : origen);
    }

    private static void forward(HttpServletRequest request, HttpServletResponse response, String pantalla)
            throws ServletException, IOException {
        String[] destino = pantalla.split("~", 2);
        if (destino.length == 2) {
            request.setAttribute("estadoVista", destino[1]);
        }
        request.getRequestDispatcher("/" + destino[0] + ".jsp").forward(request, response);
    }

    private static void vincular(HttpServletRequest request, List<Campo> campos)
            throws ReflectiveOperationException {
        Map<String, List<Object>> porBean = new LinkedHashMap<>();
        for (Campo campo : campos) {
            if (campo.tipoControl().equals("file")) {
                continue;
            }
            String[] valores = request.getParameterValues(campo.propiedad());
            if (valores == null) {
                continue;
            }
            List<Object> beans = porBean.computeIfAbsent(campo.bean(), k -> new ArrayList<>());
            Class<?> tipoBean = Class.forName(PAQUETE_BEAN + campo.bean());
            Class<?> tipo = tipo(campo.tipoJava());
            String propiedad = campo.propiedad();
            String setter = "set" + Character.toUpperCase(propiedad.charAt(0)) + propiedad.substring(1);
            var metodo = tipoBean.getMethod(setter, tipo);
            for (int i = 0; i < valores.length; i++) {
                if (valores[i].isBlank()) {
                    continue;
                }
                while (beans.size() <= i) {
                    beans.add(tipoBean.getConstructor().newInstance());
                }
                metodo.invoke(beans.get(i), convertir(tipo, valores[i]));
            }
        }
        porBean.forEach((nombre, beans) -> {
            if (!beans.isEmpty()) {
                String atributo = nombre.replace('.', '_');
                request.setAttribute(atributo, beans.get(0));
                request.setAttribute(atributo + "Filas", List.copyOf(beans));
            }
        });
        if (request.getAttribute("DetallePlanTratamientoBeanFilas") != null) {
            request.setAttribute("detallesPlan", request.getAttribute("DetallePlanTratamientoBeanFilas"));
        }
    }

    private static Class<?> tipo(String nombre) {
        return switch (nombre) {
            case "int" -> int.class;
            case "long" -> long.class;
            case "double" -> double.class;
            case "boolean" -> boolean.class;
            case "Date" -> Date.class;
            case "Time" -> Time.class;
            case "String" -> String.class;
            default -> throw new IllegalStateException("Tipo de formulario desconocido " + nombre);
        };
    }

    private static Object convertir(Class<?> tipo, String valor) {
        if (tipo == int.class) return Integer.valueOf(valor);
        if (tipo == long.class) return Long.valueOf(valor);
        if (tipo == double.class) {
            double numero = Double.parseDouble(valor);
            if (!Double.isFinite(numero)) throw new NumberFormatException(valor);
            return numero;
        }
        if (tipo == boolean.class) return Boolean.parseBoolean(valor);
        if (tipo == Time.class) return Time.valueOf(LocalTime.parse(valor));
        if (tipo == Date.class) return Date.from(LocalDate.parse(valor).atStartOfDay().toInstant(ZoneOffset.UTC));
        return valor;
    }

    private static Map<Clave, Pantalla> cargarPantallas() {
        Map<Clave, Pantalla> rutas = new LinkedHashMap<>();
        InputStream archivo = VistasHttp.class.getResourceAsStream("vistas.tsv");
        if (archivo == null) {
            throw new IllegalStateException("Falta el contrato vistas.tsv");
        }
        try (BufferedReader lineas = new BufferedReader(new InputStreamReader(archivo, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = lineas.readLine()) != null) {
                if (linea.startsWith("#") || linea.isBlank()) continue;
                String[] columnas = linea.split("\t", -1);
                List<Campo> campos = new ArrayList<>();
                if (!columnas[4].isBlank()) {
                    for (String declaracion : columnas[4].split(",")) {
                        String[] valores = declaracion.split(":");
                        campos.add(new Campo(valores[0], valores[1], valores[2], valores[3]));
                    }
                }
                Clave clave = new Clave("/" + columnas[0], columnas[1], columnas[2], columnas[3]);
                rutas.put(clave, new Pantalla(List.copyOf(campos), columnas[5]));
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer el contrato de las vistas", e);
        }
        return Map.copyOf(rutas);
    }

    private record Clave(String servlet, String pantalla, String accion, String metodo) {
    }

    private record Pantalla(List<Campo> campos, String destino) {
    }

    private record Campo(String bean, String propiedad, String tipoJava, String tipoControl) {
    }
}
