package pe.com.smylive.bean;

import java.util.Date;

/**
 * SesionClinicaBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Beans <code>AAAAAAGhM+4Fl28g8Yw=</code></li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha <code>AAAAAAGhTU8C2NBeUkQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 */
public class SesionClinicaBean {
    private int idSesion;
    private int idHistoria;
    private Date fechaSesion;
    private String piezaDental;
    private String estadoPieza;
    private String procedimiento;
    private String evolucionClinica;

    public SesionClinicaBean() {
    }

    public int getIdSesion() {
        return this.idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public int getIdHistoria() {
        return this.idHistoria;
    }

    public void setIdHistoria(int idHistoria) {
        this.idHistoria = idHistoria;
    }

    public Date getFechaSesion() {
        return this.fechaSesion;
    }

    public void setFechaSesion(Date fechaSesion) {
        this.fechaSesion = fechaSesion;
    }

    public String getPiezaDental() {
        return this.piezaDental;
    }

    public void setPiezaDental(String piezaDental) {
        this.piezaDental = piezaDental;
    }

    public String getEstadoPieza() {
        return this.estadoPieza;
    }

    public void setEstadoPieza(String estadoPieza) {
        this.estadoPieza = estadoPieza;
    }

    public String getProcedimiento() {
        return this.procedimiento;
    }

    public void setProcedimiento(String procedimiento) {
        this.procedimiento = procedimiento;
    }

    public String getEvolucionClinica() {
        return this.evolucionClinica;
    }

    public void setEvolucionClinica(String evolucionClinica) {
        this.evolucionClinica = evolucionClinica;
    }

    public SesionClinicaBean(int idSesion, int idHistoria, Date fechaSesion, String piezaDental, String estadoPieza, String procedimiento, String evolucionClinica) {
        this.idSesion = idSesion;
        this.idHistoria = idHistoria;
        this.fechaSesion = fechaSesion;
        this.piezaDental = piezaDental;
        this.estadoPieza = estadoPieza;
        this.procedimiento = procedimiento;
        this.evolucionClinica = evolucionClinica;
    }
}
