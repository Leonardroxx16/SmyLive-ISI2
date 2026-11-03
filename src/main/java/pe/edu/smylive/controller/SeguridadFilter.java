package pe.edu.smylive.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import pe.edu.smylive.model.UsuarioBean;
import pe.edu.smylive.util.Web;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

@WebFilter("/*")
public final class SeguridadFilter implements Filter {
    public static boolean permitido(UsuarioBean u,String modulo) {
        if(u==null) return false;
        if(u.es("ADMIN")) return true;
        return switch(modulo) {
            case "dashboard" -> true;
            case "pacientes","citas","horarios","notificaciones" -> u.es("RECEPCION","ODONTOLOGA");
            case "historias","planes","consultas","adjuntos" -> u.es("ODONTOLOGA");
            case "pagos","comprobante","reportes" -> u.es("RECEPCION");
            case "insumos","compras","proveedores" -> u.es("ASISTENTE");
            default -> false;
        };
    }
    public void doFilter(ServletRequest input,ServletResponse output,FilterChain chain) throws IOException,ServletException {
        HttpServletRequest r=(HttpServletRequest)input; HttpServletResponse s=(HttpServletResponse)output;
        r.setCharacterEncoding("UTF-8"); s.setCharacterEncoding("UTF-8");
        s.setHeader("X-Content-Type-Options","nosniff"); s.setHeader("Referrer-Policy","same-origin");
        String path=r.getServletPath();
        if(path.startsWith("/app")||path.equals("/login")||path.equals("/logout")) {
            s.setHeader("Cache-Control","no-store"); s.setHeader("X-Frame-Options","SAMEORIGIN");
            s.setHeader("Content-Security-Policy","default-src 'self'; style-src 'self'; script-src 'self'; img-src 'self' data:; frame-src 'self'; object-src 'none'; base-uri 'self'; form-action 'self'; frame-ancestors 'self'");
            HttpSession session=r.getSession();
            if(r.getMethod().equals("POST")) {
                String actual;
                try { actual=r.getParameter("csrf"); }
                catch(IllegalStateException ex) { s.sendError(413,"El archivo supera el límite permitido de 5 MB."); return; }
                String esperado=Web.csrf(session);
                if(actual==null || !MessageDigest.isEqual(actual.getBytes(StandardCharsets.UTF_8),esperado.getBytes(StandardCharsets.UTF_8))) { s.sendError(403,"La sesión del formulario venció. Recarga la página."); return; }
            }
            if(path.startsWith("/app")) {
                UsuarioBean u=(UsuarioBean)session.getAttribute("usuario");
                if(u==null) { s.sendRedirect(r.getContextPath()+"/login"); return; }
                String mod=Objects.toString(r.getPathInfo(),"/dashboard").replaceFirst("^/",""); if(mod.isEmpty()) mod="dashboard";
                if(!permitido(u,mod)) { s.sendError(403,"Tu rol no tiene acceso a este módulo."); return; }
            }
        }
        chain.doFilter(r,s);
    }
}
