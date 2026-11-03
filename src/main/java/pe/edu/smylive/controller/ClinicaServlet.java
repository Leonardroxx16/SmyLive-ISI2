package pe.edu.smylive.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import pe.edu.smylive.config.ConexionBD;
import pe.edu.smylive.dao.JdbcClinicaDAO;
import pe.edu.smylive.model.*;
import pe.edu.smylive.service.*;
import pe.edu.smylive.util.Web;
import java.io.*;
import java.math.BigDecimal;
import java.nio.file.*;
import java.sql.*;
import java.time.*;
import java.util.*;

@WebServlet("/app/*")
@MultipartConfig(maxFileSize=5*1024*1024,maxRequestSize=6*1024*1024,fileSizeThreshold=0)
public final class ClinicaServlet extends HttpServlet {
    private final JdbcClinicaDAO dao=new JdbcClinicaDAO();
    private final CitaService citas=new CitaService();
    private final CobranzaService cobranza=new CobranzaService();
    private final InventarioService inventario=new InventarioService();
    public static final String CITAS="SELECT ci.*,p.nombre paciente,p.telefono,h.fecha,h.inicio,h.fin,pr.nombre profesional FROM cita ci JOIN paciente p ON p.id=ci.paciente_id JOIN horario h ON h.id=ci.horario_id JOIN profesional pr ON pr.id=h.profesional_id";
    public static final String PLANES="SELECT pl.*,p.nombre paciente,COALESCE((SELECT SUM(monto) FROM pago WHERE plan_id=pl.id),0) pagado,pl.total-COALESCE((SELECT SUM(monto) FROM pago WHERE plan_id=pl.id),0) saldo FROM plan pl JOIN paciente p ON p.id=pl.paciente_id";
    private String modulo(HttpServletRequest r) { String p=Objects.toString(r.getPathInfo(),"/dashboard"); return p.length()<2?"dashboard":p.substring(1); }
    protected void doGet(HttpServletRequest r,HttpServletResponse s) throws ServletException,IOException {
        String m=modulo(r); r.setAttribute("modulo",m);
        try {
            if(m.equals("adjuntos")) { descargar(r,s); return; }
            if(m.equals("comprobante")) {
                var rows=dao.consultar("SELECT pa.*,pl.descripcion,p.nombre paciente,p.dni,u.nombre responsable FROM pago pa JOIN plan pl ON pl.id=pa.plan_id JOIN paciente p ON p.id=pl.paciente_id JOIN usuario u ON u.id=pa.autor_id WHERE pa.id=?",Web.id(r,"id"));
                if(rows.isEmpty()) { s.sendError(404);return; } r.setAttribute("comprobante",rows.get(0)); r.getRequestDispatcher("/WEB-INF/views/comprobante.jsp").forward(r,s);return;
            }
            var user=(UsuarioBean)r.getSession().getAttribute("usuario");
            if(Set.of("pacientes","citas","historias","planes","consultas").contains(m)) r.setAttribute("pacientes",dao.consultar("SELECT * FROM paciente ORDER BY nombre"));
            switch(m) {
                case "dashboard" -> {
                    r.setAttribute("resumen",dao.consultar("SELECT (SELECT COUNT(*) FROM paciente) pacientes,(SELECT COUNT(*) FROM cita ci JOIN horario h ON h.id=ci.horario_id WHERE h.fecha=? AND ci.estado<>'CANCELADA') citas,(SELECT COUNT(*) FROM insumo WHERE stock<=minimo) alertas",LocalDate.now(ZoneId.of("America/Lima"))).get(0));
                    if(user.es("ADMIN","RECEPCION","ODONTOLOGA")) r.setAttribute("citas",dao.consultar(CITAS+" WHERE h.fecha>=? AND ci.estado IN('PENDIENTE','CONFIRMADA') ORDER BY h.fecha,h.inicio FETCH FIRST 6 ROWS ONLY",LocalDate.now(ZoneId.of("America/Lima"))));
                    if(user.es("ADMIN","RECEPCION")) r.setAttribute("finanzas",dao.consultar("SELECT COALESCE(SUM(pl.total-COALESCE(pa.pagado,0)),0) saldo FROM plan pl LEFT JOIN (SELECT plan_id,SUM(monto) pagado FROM pago GROUP BY plan_id) pa ON pa.plan_id=pl.id WHERE pl.estado IN('ACEPTADO','COMPLETADO')").get(0));
                    if(user.es("ADMIN","ASISTENTE")) r.setAttribute("alertas",dao.consultar("SELECT * FROM insumo WHERE stock<=minimo ORDER BY stock"));
                }
                case "pacientes" -> {
                    String buscar=Web.opcional(r,"q",120);
                    if(!buscar.isBlank()) r.setAttribute("pacientes",dao.consultar("SELECT * FROM paciente WHERE LOWER(nombre) LIKE ? OR dni LIKE ? ORDER BY nombre","%"+buscar.toLowerCase(Locale.ROOT)+"%","%"+buscar+"%"));
                    if(r.getParameter("editar")!=null) { var rows=dao.consultar("SELECT * FROM paciente WHERE id=?",Web.id(r,"editar")); if(!rows.isEmpty())r.setAttribute("editar",rows.get(0)); }
                }
                case "citas" -> {
                    String fecha=Web.opcional(r,"fecha",10); String q=Web.opcional(r,"q",120);
                    String sql=CITAS+" WHERE (LOWER(p.nombre) LIKE ? OR p.dni LIKE ?)"; List<Object> args=new ArrayList<>(List.of("%"+q.toLowerCase(Locale.ROOT)+"%","%"+q+"%"));
                    if(!fecha.isBlank()) { sql+=" AND h.fecha=?";args.add(LocalDate.parse(fecha)); }
                    r.setAttribute("citas",dao.consultar(sql+" ORDER BY h.fecha DESC,h.inicio",args.toArray()));
                    r.setAttribute("turnos",dao.consultar("SELECT h.*,p.nombre profesional FROM horario h JOIN profesional p ON p.id=h.profesional_id WHERE h.estado='DISPONIBLE' AND (h.fecha>? OR(h.fecha=? AND h.inicio>?)) ORDER BY h.fecha,h.inicio",LocalDate.now(ZoneId.of("America/Lima")),LocalDate.now(ZoneId.of("America/Lima")),LocalTime.now(ZoneId.of("America/Lima"))));
                }
                case "horarios" -> {
                    r.setAttribute("profesionales",dao.consultar("SELECT * FROM profesional ORDER BY nombre"));
                    r.setAttribute("horarios",dao.consultar("SELECT h.*,p.nombre profesional FROM horario h JOIN profesional p ON p.id=h.profesional_id WHERE fecha>=? ORDER BY fecha,inicio,p.nombre",LocalDate.now(ZoneId.of("America/Lima"))));
                }
                case "historias" -> {
                    if(r.getParameter("paciente")!=null) {
                        long id=Web.id(r,"paciente");r.setAttribute("historias",dao.consultar("SELECT h.*,u.nombre autor FROM historia h JOIN usuario u ON u.id=h.autor_id WHERE paciente_id=? ORDER BY creado DESC",id));
                        r.setAttribute("adjuntos",dao.consultar("SELECT * FROM adjunto WHERE paciente_id=? ORDER BY creado DESC",id));
                    }
                }
                case "planes" -> r.setAttribute("planes",dao.consultar(PLANES+" ORDER BY pl.id DESC"));
                case "pagos" -> {
                    r.setAttribute("planes",dao.consultar(PLANES+" WHERE pl.estado IN('ACEPTADO','COMPLETADO') ORDER BY pl.id DESC"));
                    r.setAttribute("pagos",dao.consultar("SELECT pa.*,p.nombre paciente,pl.descripcion FROM pago pa JOIN plan pl ON pl.id=pa.plan_id JOIN paciente p ON p.id=pl.paciente_id ORDER BY pa.id DESC"));
                }
                case "insumos" -> { r.setAttribute("insumos",dao.consultar("SELECT * FROM insumo ORDER BY nombre"));r.setAttribute("movimientos",dao.consultar("SELECT m.*,i.nombre insumo,u.nombre responsable FROM movimiento m JOIN insumo i ON i.id=m.insumo_id JOIN usuario u ON u.id=m.autor_id ORDER BY m.id DESC FETCH FIRST 30 ROWS ONLY")); }
                case "proveedores" -> r.setAttribute("proveedores",dao.consultar("SELECT * FROM proveedor ORDER BY nombre"));
                case "compras" -> {
                    r.setAttribute("insumos",dao.consultar("SELECT * FROM insumo ORDER BY nombre"));r.setAttribute("proveedores",dao.consultar("SELECT * FROM proveedor ORDER BY nombre"));
                    r.setAttribute("compras",dao.consultar("SELECT c.*,i.nombre insumo,p.nombre proveedor FROM compra c JOIN insumo i ON i.id=c.insumo_id JOIN proveedor p ON p.id=c.proveedor_id ORDER BY c.id DESC"));
                }
                case "consultas" -> r.setAttribute("consultas",dao.consultar("SELECT c.*,p.nombre paciente FROM consulta_externa c JOIN paciente p ON p.id=c.paciente_id ORDER BY c.id DESC"));
                case "notificaciones" -> r.setAttribute("notificaciones",dao.consultar("SELECT n.*,p.nombre paciente,p.telefono FROM notificacion n JOIN cita c ON c.id=n.cita_id JOIN paciente p ON p.id=c.paciente_id ORDER BY n.id DESC"));
                case "reportes" -> {
                    String inicio=Web.opcional(r,"desde",10),fin=Web.opcional(r,"hasta",10);
                    LocalDate desde=inicio.isBlank()?LocalDate.now(ZoneId.of("America/Lima")).withDayOfMonth(1):LocalDate.parse(inicio),hasta=fin.isBlank()?LocalDate.now(ZoneId.of("America/Lima")):LocalDate.parse(fin);
                    if(hasta.isBefore(desde))throw new IllegalArgumentException("El final del periodo debe ser posterior al inicio.");
                    r.setAttribute("desde",desde);r.setAttribute("hasta",hasta);
                    var pagos=dao.consultar("SELECT pa.id,pa.creado,p.nombre paciente,p.dni,pa.monto,pa.metodo,pa.referencia FROM pago pa JOIN plan pl ON pl.id=pa.plan_id JOIN paciente p ON p.id=pl.paciente_id WHERE pa.creado>=? AND pa.creado<? ORDER BY pa.id DESC",desde.atStartOfDay(),hasta.plusDays(1).atStartOfDay());
                    if("csv".equals(r.getParameter("formato"))) { s.setContentType("text/csv;charset=UTF-8");s.setHeader("Content-Disposition","attachment; filename=smylive-cobranza.csv");PrintWriter w=s.getWriter();w.print('\uFEFF');w.println("Recibo,Fecha,Paciente,DNI,Monto,Metodo,Referencia");for(var row:pagos) { w.println(row.values().stream().map(Web::csv).collect(java.util.stream.Collectors.joining(","))); }return; }
                    r.setAttribute("pagos",pagos);r.setAttribute("planes",dao.consultar(PLANES+" WHERE pl.estado IN('ACEPTADO','COMPLETADO') ORDER BY pl.id DESC"));
                }
                default -> { s.sendError(404);return; }
            }
            r.getRequestDispatcher("/WEB-INF/views/panel.jsp").forward(r,s);
        }catch(IllegalArgumentException|java.time.format.DateTimeParseException ex) { s.sendError(400,"Los filtros o parámetros no son válidos."); }
        catch(SQLException ex) { throw new ServletException(ex); }
    }
    protected void doPost(HttpServletRequest r,HttpServletResponse s) throws ServletException,IOException {
        String m=modulo(r),destino=m; UsuarioBean u=(UsuarioBean)r.getSession().getAttribute("usuario");
        try {
            String accion=Web.texto(r,"accion",40);
            switch(m+":"+accion) {
                case "pacientes:guardar" -> guardarPaciente(r);
                case "citas:crear" -> citas.registrar(new CitaBean(Web.id(r,"paciente"),Web.id(r,"horario"),Web.texto(r,"motivo",500)));
                case "citas:estado" -> citas.cambiarEstado(Web.id(r,"id"),Web.texto(r,"estado",20));
                case "citas:reprogramar" -> citas.reprogramar(Web.id(r,"id"),Web.id(r,"horario"));
                case "horarios:crear" -> citas.horario(Web.id(r,"profesional"),LocalDate.parse(Web.texto(r,"fecha",10)),LocalTime.parse(Web.texto(r,"inicio",8)),LocalTime.parse(Web.texto(r,"fin",8)));
                case "horarios:bloquear" -> citas.bloquear(Web.id(r,"id"));
                case "historias:crear" -> {
                    long paciente=Web.id(r,"paciente");String pieza=Web.opcional(r,"pieza",10);
                    if(!pieza.isBlank()&&!pieza.matches("[1-4][1-8]|[5-8][1-5]"))throw new IllegalArgumentException("Usa una pieza dental válida en notación FDI, por ejemplo 16.");
                    dao.ejecutar("INSERT INTO historia(paciente_id,autor_id,antecedentes,diagnostico,indicaciones,pieza) VALUES(?,?,?,?,?,?)",paciente,u.id(),Web.texto(r,"antecedentes",2000),Web.texto(r,"diagnostico",2000),Web.texto(r,"indicaciones",2000),pieza);destino="historias?paciente="+paciente;
                }
                case "planes:crear" -> dao.ejecutar("INSERT INTO plan(paciente_id,descripcion,total) VALUES(?,?,?)",Web.id(r,"paciente"),Web.texto(r,"descripcion",1000),Web.dinero(r,"total"));
                case "planes:estado" -> cobranza.estadoPlan(Web.id(r,"id"),Web.texto(r,"estado",20));
                case "pagos:crear" -> cobranza.pagar(Web.id(r,"plan"),Web.dinero(r,"monto"),Web.texto(r,"metodo",30),Web.opcional(r,"referencia",100),u.id());
                case "insumos:crear" -> dao.ejecutar("INSERT INTO insumo(nombre,unidad,minimo) VALUES(?,?,?)",Web.texto(r,"nombre",120),Web.texto(r,"unidad",30),Web.entero(r,"minimo",0,100000));
                case "insumos:consumir" -> inventario.consumir(Web.id(r,"insumo"),Web.entero(r,"cantidad",1,100000),Web.texto(r,"motivo",200),u.id());
                case "proveedores:crear" -> {String ruc=Web.texto(r,"ruc",11);if(!ruc.matches("[0-9]{11}"))throw new IllegalArgumentException("El RUC debe tener 11 dígitos.");dao.ejecutar("INSERT INTO proveedor(ruc,nombre,contacto) VALUES(?,?,?)",ruc,Web.texto(r,"nombre",160),Web.texto(r,"contacto",160));}
                case "compras:crear" -> dao.ejecutar("INSERT INTO compra(insumo_id,proveedor_id,cantidad,costo) VALUES(?,?,?,?)",Web.id(r,"insumo"),Web.id(r,"proveedor"),Web.entero(r,"cantidad",1,100000),Web.dinero(r,"costo"));
                case "compras:recibir" -> inventario.recibir(Web.id(r,"id"),u.id());
                case "consultas:crear" -> dao.ejecutar("INSERT INTO consulta_externa(paciente_id,especialista,motivo) VALUES(?,?,?)",Web.id(r,"paciente"),Web.texto(r,"especialista",160),Web.texto(r,"motivo",1000));
                case "consultas:informe" -> {if(dao.ejecutar("UPDATE consulta_externa SET informe=?,estado='EVALUADA' WHERE id=? AND estado='PENDIENTE'",Web.texto(r,"informe",2000),Web.id(r,"id"))!=1)throw new IllegalArgumentException("La consulta ya fue evaluada.");}
                case "notificaciones:gestionar" -> {if(dao.ejecutar("UPDATE notificacion SET estado='GESTIONADA_MANUAL' WHERE id=? AND estado='PENDIENTE_MANUAL'",Web.id(r,"id"))!=1)throw new IllegalArgumentException("La notificación ya fue gestionada.");}
                case "adjuntos:subir" -> {long paciente=Web.id(r,"paciente");subir(r,u,paciente);destino="historias?paciente="+paciente;}
                default -> throw new IllegalArgumentException("Acción no reconocida.");
            }
            Web.mensaje(r,"Registro guardado correctamente.",false);
        }catch(IllegalArgumentException|java.time.format.DateTimeParseException ex) { Web.mensaje(r,ex.getMessage(),true); }
        catch(SQLException ex) { getServletContext().log("Operación rechazada en "+m,ex);String state=Objects.toString(ex.getSQLState(),"");Web.mensaje(r,state.startsWith("23")?"Revisa los datos: existe un registro duplicado o una referencia inválida.":"No se pudo guardar la operación. Revisa los registros del servidor.",true); }
        catch(IllegalStateException ex) { Web.mensaje(r,"El archivo supera el límite de 5 MB o el formulario no es válido.",true); }
        if(destino.equals("adjuntos"))destino="historias";
        s.sendRedirect(r.getContextPath()+"/app/"+destino);
    }
    private void guardarPaciente(HttpServletRequest r) throws SQLException {
        String dni=Web.texto(r,"dni",8),telefono=Web.texto(r,"telefono",15),correo=Web.opcional(r,"correo",160);
        if(!dni.matches("[0-9]{8}")) throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
        if(!telefono.matches("\\+?[0-9 ]{9,15}")) throw new IllegalArgumentException("Revisa el teléfono del paciente.");
        if(!correo.isBlank()&&!correo.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+"))throw new IllegalArgumentException("Revisa el correo electrónico.");
        String nacimiento=Web.opcional(r,"nacimiento",10);LocalDate fecha=nacimiento.isBlank()?null:LocalDate.parse(nacimiento);
        if(fecha!=null&&(fecha.isAfter(LocalDate.now(ZoneId.of("America/Lima")))||fecha.isBefore(LocalDate.of(1900,1,1))))throw new IllegalArgumentException("Revisa la fecha de nacimiento.");
        Object[] args={dni,Web.texto(r,"nombre",120),telefono,correo,fecha,Web.opcional(r,"direccion",250)};
        if(r.getParameter("id")!=null&&!r.getParameter("id").isBlank()) {Object[] update=Arrays.copyOf(args,7);update[6]=Web.id(r,"id");if(dao.ejecutar("UPDATE paciente SET dni=?,nombre=?,telefono=?,correo=?,nacimiento=?,direccion=? WHERE id=?",update)!=1)throw new IllegalArgumentException("Paciente no encontrado.");}
        else dao.ejecutar("INSERT INTO paciente(dni,nombre,telefono,correo,nacimiento,direccion) VALUES(?,?,?,?,?,?)",args);
    }
    private void subir(HttpServletRequest r,UsuarioBean u,long paciente) throws IOException,ServletException,SQLException {
        if(dao.consultar("SELECT id FROM paciente WHERE id=?",paciente).isEmpty())throw new IllegalArgumentException("Paciente no encontrado.");
        Part part=r.getPart("archivo");if(part==null||part.getSize()==0||part.getSize()>5*1024*1024)throw new IllegalArgumentException("Selecciona un PDF, PNG o JPEG de hasta 5 MB.");
        byte[] bytes;try(InputStream in=part.getInputStream()){bytes=in.readAllBytes();}
        String tipo,ext;
        if(bytes.length>=5 && new String(bytes,0,5,java.nio.charset.StandardCharsets.US_ASCII).equals("%PDF-")){tipo="application/pdf";ext=".pdf";}
        else if(bytes.length>=8 && Arrays.equals(Arrays.copyOf(bytes,8),new byte[]{(byte)137,80,78,71,13,10,26,10})){tipo="image/png";ext=".png";}
        else if(bytes.length>=3 && bytes[0]==(byte)255 && bytes[1]==(byte)216 && bytes[2]==(byte)255){tipo="image/jpeg";ext=".jpg";}
        else throw new IllegalArgumentException("El contenido del archivo no es PDF, PNG ni JPEG.");
        String nombre=Objects.toString(part.getSubmittedFileName(),"estudio").replace('\\','/');nombre=nombre.substring(nombre.lastIndexOf('/')+1);if(nombre.length()>190)nombre=nombre.substring(nombre.length()-190);
        Path carpeta=ConexionBD.datos().resolve("adjuntos");Files.createDirectories(carpeta);String archivo=UUID.randomUUID()+ext;Path file=carpeta.resolve(archivo);Files.write(file,bytes,StandardOpenOption.CREATE_NEW);
        try {dao.ejecutar("INSERT INTO adjunto(paciente_id,nombre,archivo,tipo,autor_id) VALUES(?,?,?,?,?)",paciente,nombre,archivo,tipo,u.id());}
        catch(SQLException ex){Files.deleteIfExists(file);throw ex;}
    }
    private void descargar(HttpServletRequest r,HttpServletResponse s) throws SQLException,IOException {
        var rows=dao.consultar("SELECT * FROM adjunto WHERE id=?",Web.id(r,"id"));if(rows.isEmpty()){s.sendError(404);return;}
        var a=rows.get(0);Path carpeta=ConexionBD.datos().resolve("adjuntos").normalize(),file=carpeta.resolve(a.get("archivo").toString()).normalize();
        if(!file.startsWith(carpeta)||!Files.isRegularFile(file)){s.sendError(404);return;}
        s.setContentType(a.get("tipo").toString());s.setHeader("Content-Disposition","attachment; filename=estudio-"+a.get("id")+file.toString().substring(file.toString().lastIndexOf('.')));Files.copy(file,s.getOutputStream());
    }
}
