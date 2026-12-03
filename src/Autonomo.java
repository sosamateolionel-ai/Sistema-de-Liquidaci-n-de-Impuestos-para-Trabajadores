public class Autonomo extends Trabajador {
    private static final double ALICUOTA = 0.25; // sobre la base imponible

    private double facturacionMensual;
    private double gastosDeducibles;

    public Autonomo(String nombre, String cuil, double facturacionMensual, double gastosDeducibles) {
        super(nombre, cuil);
        this.facturacionMensual = facturacionMensual;
        this.gastosDeducibles = gastosDeducibles;
    }

    public double getFacturacionMensual() { return facturacionMensual; }
    public double getGastosDeducibles() { return gastosDeducibles; }

    @Override
    public double getIngresoMensual() { return facturacionMensual; }

    @Override
    public String getCategoria() { return "AUTÓNOMO"; }

    // Se tributa sobre lo facturado menos los gastos; nunca resulta negativo
    @Override
    public double calcularImpuesto() {
        double baseImponible = Math.max(0, facturacionMensual - gastosDeducibles);
        return baseImponible * ALICUOTA;
    }

    @Override
    public String getReglaAplicada() {
        return "25% sobre (ingresos - gastos deducibles de " + dinero(gastosDeducibles) + ")";
    }
}