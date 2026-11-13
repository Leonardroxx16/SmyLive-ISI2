package pe.com.smylive.bean;

/**
 * InsumoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Beans <code>AAAAAAGhM+hwP1falCI=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede <code>AAAAAAGhTUtSTqUGbgg=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento <code>AAAAAAGhM+T0hjwJ2Tc=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds <code>AAAAAAGhTUuWIbquq+o=</code></li>
 * </ul>
 */
public class InsumoBean {
    private int idInsumo;
    private String codigo;
    private String nombre;
    private int stockActual;
    private int stockMinimo;
    private String unidadMedida;
    private int idSede;

    public InsumoBean() {
    }

    public int getIdInsumo() {
        return this.idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStockActual() {
        return this.stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public int getStockMinimo() {
        return this.stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public String getUnidadMedida() {
        return this.unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public int getIdSede() {
        return this.idSede;
    }

    public void setIdSede(int idSede) {
        this.idSede = idSede;
    }

    public InsumoBean(int idInsumo, String codigo, String nombre, int stockActual, int stockMinimo, String unidadMedida, int idSede) {
        this.idInsumo = idInsumo;
        this.codigo = codigo;
        this.nombre = nombre;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.unidadMedida = unidadMedida;
        this.idSede = idSede;
    }
}
