package pe.edu.smylive.config;

import java.nio.file.*;
import java.sql.*;
import java.io.*;
import java.util.*;

public final class ConexionBD {
    private static String url;
    private static final Properties opciones=new Properties();
    private ConexionBD() {}
    public static synchronized void configurar(String jdbcUrl) { url = jdbcUrl; opciones.clear(); }
    public static boolean sqlServer() { return url!=null && url.startsWith("jdbc:sqlserver:"); }
    public static Path datos() {
        return Path.of(System.getProperty("smylive.data.dir", Path.of(System.getProperty("catalina.base", "."), "smylive-data").toString())).toAbsolutePath();
    }
    public static Connection abrir() throws SQLException {
        if (url == null) throw new IllegalStateException("Base de datos sin inicializar");
        return DriverManager.getConnection(url, opciones);
    }
    public static synchronized void iniciar() throws Exception {
        if (url == null) {
            Path archivo=Path.of(System.getProperty("smylive.db.config",datos().getParent().resolve("database.properties").toString()));
            if(!Files.isRegularFile(archivo)) throw new IOException("Falta configurar SQL Server: ejecuta configurar-sqlserver.ps1. Archivo esperado: "+archivo);
            Properties config=new Properties();try(Reader reader=Files.newBufferedReader(archivo)){config.load(reader);}
            url=config.getProperty("jdbc.url");if(url==null||!url.startsWith("jdbc:sqlserver:"))throw new IOException("La configuración debe indicar una URL JDBC de SQL Server.");
            String user=System.getenv("SMYLIVE_DB_USER"),password=System.getenv("SMYLIVE_DB_PASSWORD");
            if(user!=null)opciones.setProperty("user",user);if(password!=null)opciones.setProperty("password",password);
        }
        Class.forName(sqlServer()?"com.microsoft.sqlserver.jdbc.SQLServerDriver":"org.h2.Driver");
        if(!sqlServer()){opciones.setProperty("user","sa");opciones.setProperty("password","");}
        try (Connection c = abrir(); InputStream in = ConexionBD.class.getResourceAsStream(sqlServer()?"/database/schema-sqlserver.sql":"/database/schema.sql")) {
            if (in == null) throw new IOException("No se encontró el esquema");
            String schema = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            for (String sql : schema.split(";")) if (!sql.isBlank()) try (Statement s = c.createStatement()) { s.execute(sql); }
        }
    }
    public static <T> T transaccion(Trabajo<T> trabajo) throws SQLException {
        try (Connection c = abrir()) {
            c.setAutoCommit(false);
            try { T result = trabajo.ejecutar(c); c.commit(); return result; }
            catch (SQLException | RuntimeException ex) { c.rollback(); throw ex; }
        }
    }
    @FunctionalInterface public interface Trabajo<T> { T ejecutar(Connection c) throws SQLException; }
}
