public class EmpleadoRelacionDependencia extends Trabajador {
    private static final double ALICUOTA_APORTES = 0.17;       // aportes y retenciones fijas
    private static final double UMBRAL_EXCEDENTE = 1_500_000;
    private static final double ALICUOTA_EXCEDENTE = 0.15;     // sobre lo que supera el umbral

    private double salarioBruto;

    public EmpleadoRelacionDependencia(String nombre, String cuil, double salarioBruto) {
        super(nombre, cuil);
        this.salarioBruto = salarioBruto;
    }

    public double getSalarioBruto() { return salarioBruto; }

    @Override
    public double getIngresoMensual() { return salarioBruto; }

    @Override
    public String getCategoria() { return "RELACIÓN DE DEPENDENCIA"; }

    @Override
    public double calcularImpuesto() {
        double aportes = salarioBruto * ALICUOTA_APORTES;
        double excedente = Math.max(0, salarioBruto - UMBRAL_EXCEDENTE);
        return aportes + excedente * ALICUOTA_EXCEDENTE;
    }

    @Override
    public String getReglaAplicada() {
        return "17% de aportes + 15% sobre el excedente de " + dinero(UMBRAL_EXCEDENTE);
    }
}