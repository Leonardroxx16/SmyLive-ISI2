package pe.com.smylive.bean;

import java.util.Date;

/**
 * PagoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_GenerarReporte <code>AAAAAAGhTUYsoXmC8qA=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta <code>AAAAAAGhTWJC+Q492Og=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 */
public class PagoBean {
    private int idPago;
    private String codigoPago;
    private Date fechaPago;
    private double monto;
    private String metodoPago;
    private String estado;
    private int idPaciente;
    private double montoRecibido;
    private double vuelto;
    private String tipoTarjeta;
    private String nroOperacion;
    private double recargo;

    public PagoBean() {
    }

    public int getIdPago() {
        return this.idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public String getCodigoPago() {
        return this.codigoPago;
    }

    public void setCodigoPago(String codigoPago) {
        this.codigoPago = codigoPago;
    }

    public Date getFechaPago() {
        return this.fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getMonto() {
        return this.monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return this.metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public double getMontoRecibido() {
        return this.montoRecibido;
    }

    public void setMontoRecibido(double montoRecibido) {
        this.montoRecibido = montoRecibido;
    }

    public double getVuelto() {
        return this.vuelto;
    }

    public void setVuelto(double vuelto) {
        this.vuelto = vuelto;
    }

    public String getTipoTarjeta() {
        return this.tipoTarjeta;
    }

    public void setTipoTarjeta(String tipoTarjeta) {
        this.tipoTarjeta = tipoTarjeta;
    }

    public String getNroOperacion() {
        return this.nroOperacion;
    }

    public void setNroOperacion(String nroOperacion) {
        this.nroOperacion = nroOperacion;
    }

    public double getRecargo() {
        return this.recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }

    public PagoBean(int idPago, String codigoPago, Date fechaPago, double monto, String metodoPago, String estado, int idPaciente, double montoRecibido, double vuelto, String tipoTarjeta, String nroOperacion, double recargo) {
        this.idPago = idPago;
        this.codigoPago = codigoPago;
        this.fechaPago = fechaPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.estado = estado;
        this.idPaciente = idPaciente;
        this.montoRecibido = montoRecibido;
        this.vuelto = vuelto;
        this.tipoTarjeta = tipoTarjeta;
        this.nroOperacion = nroOperacion;
        this.recargo = recargo;
    }
}
