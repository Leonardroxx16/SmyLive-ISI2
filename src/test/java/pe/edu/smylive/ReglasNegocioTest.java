package pe.edu.smylive;

import org.junit.jupiter.api.*;
import pe.edu.smylive.config.ConexionBD;
import pe.edu.smylive.dao.JdbcClinicaDAO;
import pe.edu.smylive.service.*;
import pe.edu.smylive.model.*;
import pe.edu.smylive.controller.SeguridadFilter;
import pe.edu.smylive.util.Claves;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;

class ReglasNegocioTest {
    JdbcClinicaDAO dao=new JdbcClinicaDAO(); CitaService citas=new CitaService();
    @BeforeEach void preparar() throws Exception {
        ConexionBD.configurar("jdbc:h2:mem:"+UUID.randomUUID()+";DB_CLOSE_DELAY=-1");ConexionBD.iniciar();
        dao.ejecutar("INSERT INTO usuario(id,nombre,correo,clave,rol) VALUES(1,'Prueba','test@example.test','hash','ADMIN')");
        dao.ejecutar("INSERT INTO paciente(id,dni,nombre,telefono) VALUES(1,'00000001','Uno','900000001'),(2,'00000002','Dos','900000002')");
        dao.ejecutar("INSERT INTO profesional(id,nombre,especialidad,cop) VALUES(1,'A','General','001'),(2,'B','General','002')");
        LocalDate manana=LocalDate.now(ZoneId.of("America/Lima")).plusDays(1);
        dao.ejecutar("INSERT INTO horario(id,profesional_id,fecha,inicio,fin) VALUES(1,1,?,'09:00','09:30'),(2,1,?,'10:00','10:30'),(3,2,?,'09:15','09:45')",manana,manana,manana);
    }
    @Test void reservaConcurrenteSoloAdmiteUnaCita() throws Exception {
        ExecutorService pool=Executors.newFixedThreadPool(2);CountDownLatch gate=new CountDownLatch(1);
        try {
            List<Future<Boolean>> results=new ArrayList<>();for(int i=1;i<=2;i++){final int p=i;results.add(pool.submit(()->{gate.await();try{citas.registrar(new CitaBean(p,1,"Evaluación"));return true;}catch(IllegalArgumentException ex){return false;}}));}
            gate.countDown();int exitos=0;for(var f:results)if(f.get(10,TimeUnit.SECONDS))exitos++;assertEquals(1,exitos);
            assertEquals(1,dao.consultar("SELECT * FROM cita").size());assertEquals("OCUPADO",dao.consultar("SELECT estado FROM horario WHERE id=1").get(0).get("estado"));
        }finally{pool.shutdownNow();}
    }
    @Test void cruceDelPacienteRevierteLaReserva() throws Exception {
        citas.registrar(new CitaBean(1,1,"Evaluación"));
        assertThrows(IllegalArgumentException.class,()->citas.registrar(new CitaBean(1,3,"Cruce")));
        assertEquals("DISPONIBLE",dao.consultar("SELECT estado FROM horario WHERE id=3").get(0).get("estado"));
    }
    @Test void reprogramarYCancelarLiberaTurnos() throws Exception {
        long id=citas.registrar(new CitaBean(1,1,"Control"));citas.reprogramar(id,2);
        assertEquals("DISPONIBLE",dao.consultar("SELECT estado FROM horario WHERE id=1").get(0).get("estado"));
        assertEquals("OCUPADO",dao.consultar("SELECT estado FROM horario WHERE id=2").get(0).get("estado"));
        citas.cambiarEstado(id,"CANCELADA");assertEquals("DISPONIBLE",dao.consultar("SELECT estado FROM horario WHERE id=2").get(0).get("estado"));
        assertThrows(IllegalArgumentException.class,()->citas.cambiarEstado(id,"CONFIRMADA"));
    }
    @Test void horarioCruceYAsistenciaFuturaRechazados() throws Exception {
        LocalDate d=LocalDate.now(ZoneId.of("America/Lima")).plusDays(1);
        assertThrows(IllegalArgumentException.class,()->citas.horario(1,d,LocalTime.of(9,15),LocalTime.of(9,45)));
        long id=citas.registrar(new CitaBean(1,1,"Control"));assertThrows(IllegalArgumentException.class,()->citas.cambiarEstado(id,"ATENDIDA"));assertThrows(IllegalArgumentException.class,()->citas.bloquear(1));
    }
    @Test void cobroNoSuperaSaldoYExigeReferencia() throws Exception {
        dao.ejecutar("INSERT INTO plan(id,paciente_id,descripcion,total,estado) VALUES(1,1,'Plan',100,'ACEPTADO')");CobranzaService cobros=new CobranzaService();
        cobros.pagar(1,new BigDecimal("60.00"),"EFECTIVO","",1);
        assertThrows(IllegalArgumentException.class,()->cobros.pagar(1,new BigDecimal("41.00"),"EFECTIVO","",1));
        assertThrows(IllegalArgumentException.class,()->cobros.pagar(1,new BigDecimal("40.00"),"YAPE","",1));
        cobros.pagar(1,new BigDecimal("40.00"),"YAPE","REF1",1);assertEquals(2,dao.consultar("SELECT * FROM pago").size());
        assertThrows(IllegalArgumentException.class,()->cobros.estadoPlan(1,"RECHAZADO"));
    }
    @Test void pagosConcurrentesNoGeneranSobrepago() throws Exception {
        dao.ejecutar("INSERT INTO plan(id,paciente_id,descripcion,total,estado) VALUES(1,1,'Plan',100,'ACEPTADO')");ExecutorService pool=Executors.newFixedThreadPool(2);CountDownLatch gate=new CountDownLatch(1);
        try{List<Future<Boolean>> results=new ArrayList<>();for(int i=0;i<2;i++)results.add(pool.submit(()->{gate.await();try{new CobranzaService().pagar(1,new BigDecimal("80.00"),"EFECTIVO","",1);return true;}catch(IllegalArgumentException ex){return false;}}));gate.countDown();int exitos=0;for(var f:results)if(f.get(10,TimeUnit.SECONDS))exitos++;assertEquals(1,exitos);}finally{pool.shutdownNow();}
    }
    @Test void compraSeRecibeUnaVezYConsumoRespetaStock() throws Exception {
        dao.ejecutar("INSERT INTO insumo(id,nombre,unidad,stock,minimo) VALUES(1,'Guantes','cajas',0,5)");dao.ejecutar("INSERT INTO proveedor(id,ruc,nombre,contacto) VALUES(1,'20000000001','Demo','Demo')");dao.ejecutar("INSERT INTO compra(id,insumo_id,proveedor_id,cantidad,costo) VALUES(1,1,1,10,50)");
        InventarioService s=new InventarioService();s.recibir(1,1);assertThrows(IllegalArgumentException.class,()->s.recibir(1,1));assertThrows(IllegalArgumentException.class,()->s.consumir(1,11,"Prueba",1));s.consumir(1,3,"Uso",1);
        assertEquals(7,((Number)dao.consultar("SELECT stock FROM insumo WHERE id=1").get(0).get("stock")).intValue());assertEquals(2,dao.consultar("SELECT * FROM movimiento").size());
    }
    @Test void clavesYPermisos() {
        String hash=Claves.crear("ClaveDePrueba");assertTrue(Claves.verificar("ClaveDePrueba",hash));assertFalse(Claves.verificar("Otra",hash));
        UsuarioBean recepcion=new UsuarioBean(1,"R","r@example.test","RECEPCION");assertTrue(SeguridadFilter.permitido(recepcion,"citas"));assertFalse(SeguridadFilter.permitido(recepcion,"historias"));
        UsuarioBean asistente=new UsuarioBean(2,"A","a@example.test","ASISTENTE");assertTrue(SeguridadFilter.permitido(asistente,"compras"));assertFalse(SeguridadFilter.permitido(asistente,"pagos"));
    }
}
