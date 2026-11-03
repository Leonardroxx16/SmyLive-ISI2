package pe.edu.smylive.dao;
import java.sql.SQLException;
import java.util.*;
public interface ClinicaDAO {
    List<Map<String,Object>> consultar(String sql, Object... parametros) throws SQLException;
    int ejecutar(String sql, Object... parametros) throws SQLException;
}
