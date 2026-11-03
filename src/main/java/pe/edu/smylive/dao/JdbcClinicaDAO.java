package pe.edu.smylive.dao;

import pe.edu.smylive.config.ConexionBD;
import java.sql.*;
import java.util.*;

public final class JdbcClinicaDAO implements ClinicaDAO {
    public List<Map<String,Object>> consultar(String sql, Object... p) throws SQLException { try (Connection c = ConexionBD.abrir()) { return consultar(c, sql, p); } }
    public int ejecutar(String sql, Object... p) throws SQLException { try (Connection c = ConexionBD.abrir()) { return ejecutar(c, sql, p); } }
    public static List<Map<String,Object>> consultar(Connection c, String sql, Object... p) throws SQLException {
        try (PreparedStatement s = preparar(c, sql, p); ResultSet rs = s.executeQuery()) {
            List<Map<String,Object>> rows = new ArrayList<>(); ResultSetMetaData md = rs.getMetaData();
            while (rs.next()) { Map<String,Object> row = new LinkedHashMap<>(); for (int i=1; i<=md.getColumnCount(); i++) row.put(md.getColumnLabel(i).toLowerCase(Locale.ROOT), rs.getObject(i)); rows.add(row); }
            return rows;
        }
    }
    public static int ejecutar(Connection c, String sql, Object... p) throws SQLException { try (PreparedStatement s = preparar(c, sql, p)) { return s.executeUpdate(); } }
    public static long insertar(Connection c, String sql, Object... p) throws SQLException {
        try (PreparedStatement s = c.prepareStatement(dialecto(sql), Statement.RETURN_GENERATED_KEYS)) { asignar(s, p); s.executeUpdate(); try (ResultSet rs=s.getGeneratedKeys()) { if (!rs.next()) throw new SQLException("Sin identificador"); return rs.getLong(1); } }
    }
    private static PreparedStatement preparar(Connection c, String sql, Object... p) throws SQLException { PreparedStatement s = c.prepareStatement(dialecto(sql)); asignar(s,p); return s; }
    private static String dialecto(String sql) {
        if(!ConexionBD.sqlServer())return sql;
        return sql.replaceAll("(?i)FROM (\\w+) WHERE (.+) FOR UPDATE$","FROM $1 WITH (UPDLOCK,HOLDLOCK,ROWLOCK) WHERE $2")
            .replaceAll("(?i)FETCH FIRST (\\d+) ROWS ONLY","OFFSET 0 ROWS FETCH NEXT $1 ROWS ONLY")
            .replaceAll("(?i)\\bplan\\b","[plan]");
    }
    private static void asignar(PreparedStatement s, Object... p) throws SQLException {
        for(int i=0;i<p.length;i++) {Object v=p[i];if(v instanceof java.time.LocalDate d)v=java.sql.Date.valueOf(d);else if(v instanceof java.time.LocalTime t)v=java.sql.Time.valueOf(t);else if(v instanceof java.time.LocalDateTime t)v=java.sql.Timestamp.valueOf(t);s.setObject(i+1,v);}
    }
    public static Map<String,Object> uno(Connection c, String sql, Object... p) throws SQLException { List<Map<String,Object>> rows=consultar(c,sql,p); if(rows.isEmpty()) throw new IllegalArgumentException("El registro ya no está disponible."); return rows.get(0); }
}
