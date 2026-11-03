package pe.edu.smylive.service;

import pe.edu.smylive.config.ConexionBD;
import pe.edu.smylive.model.CitaBean;
import java.sql.*;
import java.time.*;
import java.util.*;
import static pe.edu.smylive.dao.JdbcClinicaDAO.*;

public final class CitaService {
    public long registrar(CitaBean cita) throws SQLException {
        return ConexionBD.transaccion(c -> {
            Map<String,Object> h = reservar(c,cita.horario());
            validarPaciente(c,cita.paciente(),h,0);
            long id = insertar(c,"INSERT INTO cita(paciente_id,horario_id,motivo) VALUES(?,?,?)",cita.paciente(),cita.horario(),cita.motivo());
            aviso(c,id,"Cita registrada para " + h.get("fecha") + " a las " + h.get("inicio") + ". Confirmación pendiente."); return id;
        });
    }
    public void cambiarEstado(long id, String estado) throws SQLException {
        if (!Set.of("CONFIRMADA","ATENDIDA","INASISTENCIA","CANCELADA").contains(estado)) throw new IllegalArgumentException("Estado no válido.");
        ConexionBD.transaccion(c -> {
            Map<String,Object> cita = uno(c,"SELECT * FROM cita WHERE id=? FOR UPDATE",id);
            String actual=cita.get("estado").toString();
            if (!Set.of("PENDIENTE","CONFIRMADA").contains(actual)) throw new IllegalArgumentException("La cita ya está cerrada.");
            if (estado.equals("CONFIRMADA") && !actual.equals("PENDIENTE")) throw new IllegalArgumentException("La cita ya está confirmada.");
            if (Set.of("ATENDIDA","INASISTENCIA").contains(estado)) {
                Map<String,Object> h=uno(c,"SELECT * FROM horario WHERE id=?",cita.get("horario_id"));
                if (inicio(h).isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) throw new IllegalArgumentException("No puedes registrar asistencia antes del inicio de la cita.");
            }
            ejecutar(c,"UPDATE cita SET estado=? WHERE id=?",estado,id);
            if (estado.equals("CANCELADA")) ejecutar(c,"UPDATE horario SET estado='DISPONIBLE' WHERE id=?",cita.get("horario_id"));
            aviso(c,id,"Estado de cita actualizado: " + estado); return null;
        });
    }
    public void reprogramar(long id, long destino) throws SQLException {
        ConexionBD.transaccion(c -> {
            Map<String,Object> cita=uno(c,"SELECT * FROM cita WHERE id=? FOR UPDATE",id);
            if (!Set.of("PENDIENTE","CONFIRMADA").contains(cita.get("estado").toString())) throw new IllegalArgumentException("Solo se reprograman citas pendientes o confirmadas.");
            Map<String,Object> h=reservar(c,destino); validarPaciente(c,((Number)cita.get("paciente_id")).longValue(),h,id);
            ejecutar(c,"UPDATE horario SET estado='DISPONIBLE' WHERE id=?",cita.get("horario_id"));
            ejecutar(c,"UPDATE cita SET horario_id=?,estado='PENDIENTE' WHERE id=?",destino,id);
            aviso(c,id,"Cita reprogramada al " + h.get("fecha") + " a las " + h.get("inicio") + ". Confirmación pendiente."); return null;
        });
    }
    private Map<String,Object> reservar(Connection c,long id) throws SQLException {
        Map<String,Object> h=uno(c,"SELECT * FROM horario WHERE id=? FOR UPDATE",id);
        if (!h.get("estado").equals("DISPONIBLE") || !inicio(h).isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) throw new IllegalArgumentException("Ese turno ya no está disponible. Elige otro horario.");
        ejecutar(c,"UPDATE horario SET estado='OCUPADO' WHERE id=?",id); return h;
    }
    private void validarPaciente(Connection c,long id,Map<String,Object> h,long excluir) throws SQLException {
        uno(c,"SELECT id FROM paciente WHERE id=? FOR UPDATE",id);
        if (!consultar(c,"SELECT ci.id FROM cita ci JOIN horario h ON h.id=ci.horario_id WHERE ci.paciente_id=? AND ci.id<>? AND ci.estado<>'CANCELADA' AND h.fecha=? AND h.inicio<? AND h.fin>?",id,excluir,h.get("fecha"),h.get("fin"),h.get("inicio")).isEmpty()) throw new IllegalArgumentException("El paciente ya tiene una cita que coincide con este turno.");
    }
    private LocalDateTime inicio(Map<String,Object> h) { return LocalDateTime.of(((java.sql.Date)h.get("fecha")).toLocalDate(),((Time)h.get("inicio")).toLocalTime()); }
    private void aviso(Connection c,long id,String mensaje) throws SQLException { ejecutar(c,"INSERT INTO notificacion(cita_id,mensaje) VALUES(?,?)",id,mensaje); }
    public void horario(long profesional,LocalDate fecha,LocalTime inicio,LocalTime fin) throws SQLException {
        if (fecha.isBefore(LocalDate.now(ZoneId.of("America/Lima"))) || !fin.isAfter(inicio) || inicio.isBefore(LocalTime.of(7,0)) || fin.isAfter(LocalTime.of(21,0)) || Duration.between(inicio,fin).toMinutes()<15) throw new IllegalArgumentException("Revisa el horario: desde hoy, entre 07:00 y 21:00, y duración mínima de 15 minutos.");
        ConexionBD.transaccion(c -> {
            uno(c,"SELECT id FROM profesional WHERE id=? FOR UPDATE",profesional);
            if (!consultar(c,"SELECT id FROM horario WHERE profesional_id=? AND fecha=? AND inicio<? AND fin>?",profesional,fecha,fin,inicio).isEmpty()) throw new IllegalArgumentException("El horario se cruza con otro turno de la odontóloga.");
            ejecutar(c,"INSERT INTO horario(profesional_id,fecha,inicio,fin) VALUES(?,?,?,?)",profesional,fecha,inicio,fin); return null;
        });
    }
    public void bloquear(long id) throws SQLException {
        ConexionBD.transaccion(c -> { Map<String,Object> h=uno(c,"SELECT * FROM horario WHERE id=? FOR UPDATE",id);
            if(h.get("estado").equals("OCUPADO")) throw new IllegalArgumentException("Reprograma o cancela la cita antes de bloquear su turno.");
            ejecutar(c,"UPDATE horario SET estado=? WHERE id=?",h.get("estado").equals("BLOQUEADO")?"DISPONIBLE":"BLOQUEADO",id); return null;
        });
    }
}
