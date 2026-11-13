package pe.com.smylive.bean;

/**
 * EspecialistaBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Beans <code>AAAAAAGhMesygctD+uc=</code></li>
 * <li>Atencion de consultas externas / DC_ConsultarEspecialistas <code>AAAAAAGhMehOE4qv07s=</code></li>
 * </ul>
 */
public class EspecialistaBean {
    private int idPersonalMedico;
    private String dni;
    private String nombres;
    private String apellidos;
    private String numeroCOP;
    private String numeroRNE;
    private String especialidad;
    private String institucionOrigen;
    private String telefono;
    private String correo;
    private String modalidadAtencion;

    public EspecialistaBean() {
    }

    public int getIdPersonalMedico() {
        return this.idPersonalMedico;
    }

    public void setIdPersonalMedico(int idPersonalMedico) {
        this.idPersonalMedico = idPersonalMedico;
    }

    public String getDni() {
        return this.dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return this.nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNumeroCOP() {
        return this.numeroCOP;
    }

    public void setNumeroCOP(String numeroCOP) {
        this.numeroCOP = numeroCOP;
    }

    public String getNumeroRNE() {
        return this.numeroRNE;
    }

    public void setNumeroRNE(String numeroRNE) {
        this.numeroRNE = numeroRNE;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getInstitucionOrigen() {
        return this.institucionOrigen;
    }

    public void setInstitucionOrigen(String institucionOrigen) {
        this.institucionOrigen = institucionOrigen;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return this.correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getModalidadAtencion() {
        return this.modalidadAtencion;
    }

    public void setModalidadAtencion(String modalidadAtencion) {
        this.modalidadAtencion = modalidadAtencion;
    }

    public EspecialistaBean(int idPersonalMedico, String dni, String nombres, String apellidos, String numeroCOP, String numeroRNE, String especialidad, String institucionOrigen, String telefono, String correo, String modalidadAtencion) {
        this.idPersonalMedico = idPersonalMedico;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.numeroCOP = numeroCOP;
        this.numeroRNE = numeroRNE;
        this.especialidad = especialidad;
        this.institucionOrigen = institucionOrigen;
        this.telefono = telefono;
        this.correo = correo;
        this.modalidadAtencion = modalidadAtencion;
    }
}
