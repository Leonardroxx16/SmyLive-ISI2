package pe.com.smylive.dao;

import pe.com.smylive.bean.CuentaPaciente;

/**
 * CuentaPacienteDAOImpl.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 */
public class CuentaPacienteDAOImpl implements ICuentaPacienteDAO {

    @Override
    public CuentaPaciente buscarPorDni(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CuentaPacienteDAOImpl.buscarPorDni.");
    }

    @Override
    public boolean actualizarSaldo(int idCuenta, double saldo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CuentaPacienteDAOImpl.actualizarSaldo.");
    }

    @Override
    public double obtenerSaldo(int idCuenta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CuentaPacienteDAOImpl.obtenerSaldo.");
    }
}
