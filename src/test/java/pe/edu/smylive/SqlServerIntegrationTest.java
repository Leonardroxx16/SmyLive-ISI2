package pe.edu.smylive;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import pe.edu.smylive.config.ConexionBD;
import pe.edu.smylive.dao.JdbcClinicaDAO;
import pe.edu.smylive.model.CitaBean;
import pe.edu.smylive.service.*;
import java.io.Reader;
import java.nio.file.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import static pe.edu.smylive.dao.JdbcClinicaDAO.*;
import static org.junit.jupiter.api.Assertions.*;

/** Prueba optativa contra SQL Server real. Crea y elimina exclusivamente sus propias filas. */
@EnabledIfEnvironmentVariable(named="SMYLIVE_SQL_INTEGRATION",matches="true")
class SqlServerIntegrationTest {
    @Test void flujoRealDeCitasPagosEInventario() throws Exception {
        Properties config=new Properties();try(Reader r=Files.newBufferedReader(Path.of("runtime/database.properties"))){config.load(r);}
        ConexionBD.configurar(config.getProperty("jdbc.url"));ConexionBD.iniciar();
        try(var c=ConexionBD.abrir()){assertEquals("Microsoft SQL Server",c.getMetaData().getDatabaseProductName());}
        JdbcClinicaDAO dao=new JdbcClinicaDAO();String tag="TEST-"+UUID.randomUUID();
        long[] ids=new long[4];
        try {
            ConexionBD.transaccion(c->{
                String dni=String.format("%08d",new java.security.SecureRandom().nextInt(100000000));
                ids[0]=insertar(c,"INSERT INTO paciente(dni,nombre,telefono) VALUES(?,?,?)",dni,tag,"900000099");
                ids[1]=insertar(c,"INSERT INTO profesional(nombre,especialidad,cop) VALUES(?,?,?)",tag,"Pruebas",tag.substring(0,18));
                ids[2]=insertar(c,"INSERT INTO insumo(nombre,unidad,stock,minimo) VALUES(?,?,?,?)",tag,"cajas",0,5);
                ids[3]=insertar(c,"INSERT INTO proveedor(ruc,nombre,contacto) VALUES(?,?,?)","29"+String.format("%09d",new java.security.SecureRandom().nextInt(1000000000)),tag,"demo@example.test");return null;
            });
            CitaService citas=new CitaService();LocalDate fecha=LocalDate.now(ZoneId.of("America/Lima")).plusDays(2);
            citas.horario(ids[1],fecha,LocalTime.of(9,0),LocalTime.of(9,30));citas.horario(ids[1],fecha,LocalTime.of(10,0),LocalTime.of(10,30));
            assertThrows(IllegalArgumentException.class,()->citas.horario(ids[1],fecha,LocalTime.of(9,15),LocalTime.of(9,45)));
            var turnos=dao.consultar("SELECT id FROM horario WHERE profesional_id=? ORDER BY inicio",ids[1]);long t1=((Number)turnos.get(0).get("id")).longValue(),t2=((Number)turnos.get(1).get("id")).longValue();
            long cita=citas.registrar(new CitaBean(ids[0],t1,"Prueba de integración SQL Server"));
            assertThrows(IllegalArgumentException.class,()->citas.registrar(new CitaBean(ids[0],t1,"Duplicado")));
            citas.cambiarEstado(cita,"CONFIRMADA");citas.reprogramar(cita,t2);citas.cambiarEstado(cita,"CANCELADA");
            assertEquals("DISPONIBLE",dao.consultar("SELECT estado FROM horario WHERE id=?",t1).get(0).get("estado"));
            assertEquals("DISPONIBLE",dao.consultar("SELECT estado FROM horario WHERE id=?",t2).get(0).get("estado"));
            long plan=ConexionBD.transaccion(c->insertar(c,"INSERT INTO plan(paciente_id,descripcion,total) VALUES(?,?,?)",ids[0],tag,new BigDecimal("100.00")));
            CobranzaService cobros=new CobranzaService();cobros.estadoPlan(plan,"ACEPTADO");long autor=((Number)dao.consultar("SELECT id FROM usuario WHERE correo='admin@smylive.local'").get(0).get("id")).longValue();
            cobros.pagar(plan,new BigDecimal("60.00"),"EFECTIVO","",autor);
            assertThrows(IllegalArgumentException.class,()->cobros.pagar(plan,new BigDecimal("41.00"),"EFECTIVO","",autor));
            cobros.pagar(plan,new BigDecimal("40.00"),"YAPE","PRUEBA",autor);cobros.estadoPlan(plan,"COMPLETADO");
            long compra=ConexionBD.transaccion(c->insertar(c,"INSERT INTO compra(insumo_id,proveedor_id,cantidad,costo) VALUES(?,?,?,?)",ids[2],ids[3],10,new BigDecimal("50.00")));
            InventarioService inventario=new InventarioService();inventario.recibir(compra,autor);assertThrows(IllegalArgumentException.class,()->inventario.recibir(compra,autor));inventario.consumir(ids[2],3,"Prueba SQL Server",autor);
            assertEquals(7,((Number)dao.consultar("SELECT stock FROM insumo WHERE id=?",ids[2]).get(0).get("stock")).intValue());
        } finally {
            ConexionBD.transaccion(c->{
                ejecutar(c,"DELETE FROM notificacion WHERE cita_id IN(SELECT id FROM cita WHERE paciente_id=?)",ids[0]);
                ejecutar(c,"DELETE FROM cita WHERE paciente_id=?",ids[0]);ejecutar(c,"DELETE FROM horario WHERE profesional_id=?",ids[1]);
                ejecutar(c,"DELETE FROM pago WHERE plan_id IN(SELECT id FROM plan WHERE paciente_id=?)",ids[0]);ejecutar(c,"DELETE FROM plan WHERE paciente_id=?",ids[0]);
                ejecutar(c,"DELETE FROM paciente WHERE id=?",ids[0]);ejecutar(c,"DELETE FROM profesional WHERE id=?",ids[1]);
                ejecutar(c,"DELETE FROM movimiento WHERE insumo_id=?",ids[2]);ejecutar(c,"DELETE FROM compra WHERE insumo_id=?",ids[2]);ejecutar(c,"DELETE FROM insumo WHERE id=?",ids[2]);ejecutar(c,"DELETE FROM proveedor WHERE id=?",ids[3]);return null;
            });
        }
    }
}
