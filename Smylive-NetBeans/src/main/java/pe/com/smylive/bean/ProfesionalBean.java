package pe.com.smylive.bean;

/**
 * ProfesionalBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Beans <code>AAAAAAGhNAF9Vs0KnEE=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * </ul>
 */
public class ProfesionalBean {
    private int idProfesional;
    private String nombres;
    private String tipoProfesional;
    private String especialidad;
    private boolean activo;

    public ProfesionalBean() {
    }

    public int getIdProfesional() {
        return this.idProfesional;
    }

    public void setIdProfesional(int idProfesional) {
        this.idProfesional = idProfesional;
    }

    public String getNombres() {
        return this.nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getTipoProfesional() {
        return this.tipoProfesional;
    }

    public void setTipoProfesional(String tipoProfesional) {
        this.tipoProfesional = tipoProfesional;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public boolean getActivo() {
        return this.activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public ProfesionalBean(int idProfesional, String nombres, String tipoProfesional, String especialidad, boolean activo) {
        this.idProfesional = idProfesional;
        this.nombres = nombres;
        this.tipoProfesional = tipoProfesional;
        this.especialidad = especialidad;
        this.activo = activo;
    }
}
