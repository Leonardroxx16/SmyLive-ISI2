package pe.com.smylive.bean;

/**
 * Paciente.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 */
public class Paciente {
    private int idPaciente;
    private String dni;
    private String nombres;
    private String apellidos;

    public Paciente() {
    }

    public Paciente(int idPaciente, String dni, String nombres, String apellidos) {
        this.idPaciente = idPaciente;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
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
}
