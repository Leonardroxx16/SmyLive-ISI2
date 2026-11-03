package pe.edu.smylive.service;

import pe.edu.smylive.config.ConexionBD;
import java.sql.*;
import java.util.*;
import static pe.edu.smylive.dao.JdbcClinicaDAO.*;

public final class InventarioService {
    public void recibir(long compra,long autor) throws SQLException {
        ConexionBD.transaccion(c -> {
            Map<String,Object> p=uno(c,"SELECT * FROM compra WHERE id=? FOR UPDATE",compra);
            if(!p.get("estado").equals("PENDIENTE")) throw new IllegalArgumentException("Esta compra ya fue recibida.");
            ejecutar(c,"UPDATE insumo SET stock=stock+? WHERE id=?",p.get("cantidad"),p.get("insumo_id"));
            ejecutar(c,"UPDATE compra SET estado='RECIBIDA' WHERE id=?",compra);
            ejecutar(c,"INSERT INTO movimiento(insumo_id,cantidad,motivo,autor_id) VALUES(?,?,?,?)",p.get("insumo_id"),p.get("cantidad"),"Recepción de compra #"+compra,autor);return null;
        });
    }
    public void consumir(long insumo,int cantidad,String motivo,long autor) throws SQLException {
        if(cantidad<=0) throw new IllegalArgumentException("La cantidad debe ser positiva.");
        ConexionBD.transaccion(c -> {
            Map<String,Object> i=uno(c,"SELECT * FROM insumo WHERE id=? FOR UPDATE",insumo);
            if(((Number)i.get("stock")).intValue()<cantidad) throw new IllegalArgumentException("Stock insuficiente.");
            ejecutar(c,"UPDATE insumo SET stock=stock-? WHERE id=?",cantidad,insumo);
            ejecutar(c,"INSERT INTO movimiento(insumo_id,cantidad,motivo,autor_id) VALUES(?,?,?,?)",insumo,-cantidad,motivo,autor);return null;
        });
    }
}
