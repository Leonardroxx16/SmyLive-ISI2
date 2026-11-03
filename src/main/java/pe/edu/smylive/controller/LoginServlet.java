package pe.edu.smylive.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import pe.edu.smylive.dao.JdbcClinicaDAO;
import pe.edu.smylive.model.UsuarioBean;
import pe.edu.smylive.util.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

@WebServlet(urlPatterns={"/login","/logout"})
public final class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest r,HttpServletResponse s) throws ServletException,IOException {
        if(r.getServletPath().equals("/logout")) { s.sendError(405); return; }
        if(r.getSession().getAttribute("usuario")!=null) { s.sendRedirect(r.getContextPath()+"/app/dashboard"); return; }
        Web.csrf(r.getSession()); r.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(r,s);
    }
    protected void doPost(HttpServletRequest r,HttpServletResponse s) throws ServletException,IOException {
        if(r.getServletPath().equals("/logout")) { r.getSession().invalidate(); s.sendRedirect(r.getContextPath()+"/"); return; }
        HttpSession session=r.getSession(); long ahora=System.currentTimeMillis();
        Long bloqueo=(Long)session.getAttribute("bloqueo");
        if(bloqueo!=null && ahora<bloqueo) { r.setAttribute("error","Demasiados intentos. Espera un minuto."); r.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(r,s); return; }
        try {
            String correo=Web.texto(r,"correo",160).toLowerCase(Locale.ROOT), clave=Web.texto(r,"clave",200);
            var rows=new JdbcClinicaDAO().consultar("SELECT * FROM usuario WHERE correo=?",correo);
            String hash=rows.isEmpty()?"invalid:invalid":rows.get(0).get("clave").toString();
            if(rows.isEmpty() || !Claves.verificar(clave,hash)) {
                int intentos=Optional.ofNullable((Integer)session.getAttribute("intentos")).orElse(0)+1;
                session.setAttribute("intentos",intentos); if(intentos>=8) { session.setAttribute("bloqueo",ahora+60000); session.setAttribute("intentos",0); }
                r.setAttribute("error","Correo o contraseña incorrectos."); r.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(r,s); return;
            }
            var u=rows.get(0); r.changeSessionId(); session.removeAttribute("csrf"); session.removeAttribute("intentos"); session.removeAttribute("bloqueo");
            session.setAttribute("usuario",new UsuarioBean(((Number)u.get("id")).longValue(),u.get("nombre").toString(),correo,u.get("rol").toString()));
            Web.csrf(session); s.sendRedirect(r.getContextPath()+"/app/dashboard");
        } catch(IllegalArgumentException ex) { r.setAttribute("error",ex.getMessage()); r.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(r,s); }
        catch(SQLException ex) { throw new ServletException(ex); }
    }
}
