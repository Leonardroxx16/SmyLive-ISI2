package pe.edu.smylive.service;

import pe.edu.smylive.config.ConexionBD;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
import static pe.edu.smylive.dao.JdbcClinicaDAO.*;

public final class CobranzaService {
    public long pagar(long plan, BigDecimal monto, String metodo, String referencia,long autor) throws SQLException {
        if (monto==null || monto.signum()<=0 || monto.scale()>2) throw new IllegalArgumentException("Monto no válido.");
        if (!Set.of("EFECTIVO","YAPE","PLIN","TRANSFERENCIA","TARJETA").contains(metodo)) throw new IllegalArgumentException("Método de pago no válido.");
        if(!metodo.equals("EFECTIVO") && referencia.isBlank()) throw new IllegalArgumentException("Registra la referencia de la operación.");
        return ConexionBD.transaccion(c -> {
            Map<String,Object> p=uno(c,"SELECT * FROM plan WHERE id=? FOR UPDATE",plan);
            if(!Set.of("ACEPTADO","COMPLETADO").contains(p.get("estado").toString())) throw new IllegalArgumentException("Primero acepta el plan de tratamiento.");
            BigDecimal pagado=(BigDecimal)uno(c,"SELECT COALESCE(SUM(monto),0) AS total FROM pago WHERE plan_id=?",plan).get("total");
            if (monto.compareTo(((BigDecimal)p.get("total")).subtract(pagado))>0) throw new IllegalArgumentException("El pago supera el saldo pendiente del plan.");
            return insertar(c,"INSERT INTO pago(plan_id,monto,metodo,referencia,autor_id) VALUES(?,?,?,?,?)",plan,monto,metodo,referencia,autor);
        });
    }
    public void estadoPlan(long id,String estado) throws SQLException {
        if(!Set.of("ACEPTADO","COMPLETADO","RECHAZADO").contains(estado)) throw new IllegalArgumentException("Estado de plan no válido.");
        ConexionBD.transaccion(c -> {
            Map<String,Object> p=uno(c,"SELECT * FROM plan WHERE id=? FOR UPDATE",id);
            String actual=p.get("estado").toString();
            if(actual.equals("COMPLETADO")||actual.equals("RECHAZADO") || (estado.equals("ACEPTADO")&&!actual.equals("PROPUESTO")) || (estado.equals("COMPLETADO")&&!actual.equals("ACEPTADO"))) throw new IllegalArgumentException("El cambio de estado no corresponde al estado actual del plan.");
            BigDecimal pagado=(BigDecimal)uno(c,"SELECT COALESCE(SUM(monto),0) AS total FROM pago WHERE plan_id=?",id).get("total");
            if(estado.equals("RECHAZADO") && pagado.signum()>0) throw new IllegalArgumentException("No se rechaza un plan con pagos registrados.");
            ejecutar(c,"UPDATE plan SET estado=? WHERE id=?",estado,id);return null;
        });
    }
}
