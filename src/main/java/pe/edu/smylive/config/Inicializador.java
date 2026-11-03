package pe.edu.smylive.config;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import pe.edu.smylive.util.Claves;
import java.time.*;
import static pe.edu.smylive.dao.JdbcClinicaDAO.*;

@WebListener
public final class Inicializador implements ServletContextListener {
    public void contextInitialized(ServletContextEvent event) {
        try { ConexionBD.iniciar(); sembrar(); }
        catch(Exception ex) { throw new IllegalStateException("No se pudo iniciar SMYLIVE",ex); }
    }
    public static void sembrar() throws Exception {
        ConexionBD.transaccion(c -> {
            if(!consultar(c,"SELECT id FROM usuario").isEmpty()) return null;
            String clave=Claves.crear("SmyLive2026!");
            for(String[] u:new String[][]{{"Administración","admin","ADMIN"},{"Recepción","recepcion","RECEPCION"},{"Dra. Valeria Torres","odontologa","ODONTOLOGA"},{"Asistencia dental","asistente","ASISTENTE"}})
                ejecutar(c,"INSERT INTO usuario(nombre,correo,clave,rol) VALUES(?,?,?,?)",u[0],u[1]+"@smylive.local",clave,u[2]);
            ejecutar(c,"INSERT INTO profesional(nombre,especialidad,cop) VALUES(?,?,?)","Dra. Valeria Torres","Odontología integral","DEMO-001");
            ejecutar(c,"INSERT INTO profesional(nombre,especialidad,cop) VALUES(?,?,?)","Dra. Camila Ríos","Ortodoncia","DEMO-002");
            ejecutar(c,"INSERT INTO paciente(dni,nombre,telefono,correo,nacimiento,direccion) VALUES(?,?,?,?,?,?)","00000001","Lucía Mendoza (demo)","900000001","lucia@example.test",LocalDate.of(1998,4,12),"Dirección de demostración");
            ejecutar(c,"INSERT INTO paciente(dni,nombre,telefono,correo,nacimiento,direccion) VALUES(?,?,?,?,?,?)","00000002","Mateo Salazar (demo)","900000002","mateo@example.test",LocalDate.of(2001,8,20),"Dirección de demostración");
            ejecutar(c,"INSERT INTO paciente(dni,nombre,telefono,correo,nacimiento,direccion) VALUES(?,?,?,?,?,?)","00000003","Valentina Ruiz (demo)","900000003","valentina@example.test",LocalDate.of(1995,1,5),"Dirección de demostración");
            LocalDate hoy=LocalDate.now(ZoneId.of("America/Lima"));
            for(int d=0;d<7;d++) for(int p=1;p<=2;p++) for(int hora=9;hora<18;hora++) {
                if(hora==13) continue;
                ejecutar(c,"INSERT INTO horario(profesional_id,fecha,inicio,fin) VALUES(?,?,?,?)",p,hoy.plusDays(d),LocalTime.of(hora,0),LocalTime.of(hora,30));
            }
            long turno=((Number)uno(c,"SELECT id FROM horario WHERE fecha=? AND profesional_id=1 AND inicio='10:00:00'",hoy.plusDays(1)).get("id")).longValue();
            ejecutar(c,"INSERT INTO cita(paciente_id,horario_id,motivo,estado) VALUES(?,?,?,?)",1,turno,"Evaluación general","CONFIRMADA");
            ejecutar(c,"UPDATE horario SET estado='OCUPADO' WHERE id=?",turno);
            ejecutar(c,"INSERT INTO plan(paciente_id,descripcion,total,estado) VALUES(?,?,?,?)",1,"Evaluación, profilaxis y restauración de pieza 16",350,"ACEPTADO");
            ejecutar(c,"INSERT INTO pago(plan_id,monto,metodo,referencia,autor_id) VALUES(?,?,?,?,?)",1,175,"EFECTIVO","Adelanto de demostración",1);
            ejecutar(c,"INSERT INTO insumo(nombre,unidad,stock,minimo) VALUES(?,?,?,?)","Guantes de nitrilo","cajas",8,10);
            ejecutar(c,"INSERT INTO insumo(nombre,unidad,stock,minimo) VALUES(?,?,?,?)","Resina fotocurable","jeringas",18,5);
            ejecutar(c,"INSERT INTO insumo(nombre,unidad,stock,minimo) VALUES(?,?,?,?)","Mascarillas quirúrgicas","cajas",12,5);
            ejecutar(c,"INSERT INTO proveedor(ruc,nombre,contacto) VALUES(?,?,?)","20000000001","Dental Supply (demo)","proveedor@example.test");
            ejecutar(c,"INSERT INTO notificacion(cita_id,mensaje) VALUES(?,?)",1,"Recordatorio de evaluación general. Contacto manual pendiente.");
            return null;
        });
    }
}
