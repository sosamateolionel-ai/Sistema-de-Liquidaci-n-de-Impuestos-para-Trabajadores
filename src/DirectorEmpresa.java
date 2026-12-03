public class DirectorEmpresa extends Trabajador {
    private static final double LIMITE_TRAMO = 3_000_000;
    private static final double ALICUOTA_TRAMO_1 = 0.25; // hasta el límite
    private static final double ALICUOTA_TRAMO_2 = 0.35; // sobre el excedente

    private double honorariosMensuales;
    private String cargo;

    public DirectorEmpresa(String nombre, String cuil, double honorariosMensuales, String cargo) {
        super(nombre, cuil);
        this.honorariosMensuales = honorariosMensuales;
        this.cargo = cargo;
    }

    public double getHonorariosMensuales() { return honorariosMensuales; }
    public String getCargo() { return cargo; }

    @Override
    public double getIngresoMensual() { return honorariosMensuales; }

    @Override
    public String getCategoria() { return "DIRECTOR"; }

    // Alícuota progresiva por tramos
    @Override
    public double calcularImpuesto() {
        double tramo1 = Math.min(honorariosMensuales, LIMITE_TRAMO);
        double tramo2 = Math.max(0, honorariosMensuales - LIMITE_TRAMO);
        return tramo1 * ALICUOTA_TRAMO_1 + tramo2 * ALICUOTA_TRAMO_2;
    }

    @Override
    public String getReglaAplicada() {
        return "25% hasta " + dinero(LIMITE_TRAMO) + " + 35% sobre el excedente";
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo: " + cargo;
    }
}