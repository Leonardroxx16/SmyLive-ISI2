package pe.edu.smylive.util;

import jakarta.servlet.http.*;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.*;

public final class Web {
    private Web() {}
    public static String h(Object v) { return v == null ? "" : v.toString().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;"); }
    public static String texto(HttpServletRequest r, String n, int max) { String s = Objects.toString(r.getParameter(n), "").strip(); if (s.isEmpty() || s.length() > max) throw new IllegalArgumentException("Revisa el campo " + n + " (máximo " + max + " caracteres)."); return s; }
    public static String opcional(HttpServletRequest r, String n, int max) { String s = Objects.toString(r.getParameter(n), "").strip(); if (s.length() > max) throw new IllegalArgumentException("El campo " + n + " es demasiado largo."); return s; }
    public static long id(HttpServletRequest r, String n) { try { long v = Long.parseLong(r.getParameter(n)); if (v > 0) return v; } catch (Exception ignored) {} throw new IllegalArgumentException("Selecciona un registro válido: " + n); }
    public static BigDecimal dinero(HttpServletRequest r, String n) { try { BigDecimal v = new BigDecimal(r.getParameter(n)).setScale(2, java.math.RoundingMode.UNNECESSARY); if (v.signum() > 0 && v.compareTo(new BigDecimal("9999999.99")) <= 0) return v; } catch (Exception ignored) {} throw new IllegalArgumentException("Ingresa un monto válido con hasta dos decimales."); }
    public static int entero(HttpServletRequest r, String n, int min, int max) { try { int v = Integer.parseInt(r.getParameter(n)); if (v >= min && v <= max) return v; } catch (Exception ignored) {} throw new IllegalArgumentException("Revisa la cantidad: " + n); }
    public static String csrf(HttpSession s) { String t = (String)s.getAttribute("csrf"); if (t == null) { byte[] b = new byte[32]; new SecureRandom().nextBytes(b); t = Base64.getUrlEncoder().withoutPadding().encodeToString(b); s.setAttribute("csrf", t); } return t; }
    public static void mensaje(HttpServletRequest r, String m, boolean error) { r.getSession().setAttribute(error ? "error" : "mensaje", m); }
    public static String dinero(Object v) { return String.format(new Locale("es", "PE"), "S/ %,.2f", v == null ? BigDecimal.ZERO : new BigDecimal(v.toString())); }
    public static String csv(Object v) { String s = Objects.toString(v, ""); if (s.matches("^[=+@\\-\\t\\r].*")) s = "'" + s; return "\"" + s.replace("\"", "\"\"") + "\""; }
}
