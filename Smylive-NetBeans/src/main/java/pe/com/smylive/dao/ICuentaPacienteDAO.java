package pe.com.smylive.dao;

import pe.com.smylive.bean.CuentaPaciente;

/**
 * ICuentaPacienteDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 */
public interface ICuentaPacienteDAO {

    public CuentaPaciente buscarPorDni(String dni);

    public double obtenerSaldo(int idCuenta);

    public boolean actualizarSaldo(int idCuenta, double saldo);
}
