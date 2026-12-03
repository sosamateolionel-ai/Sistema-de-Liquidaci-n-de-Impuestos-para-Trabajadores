import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EstudioContable {
    private String nombre;
    private int procesados = 0;
    private double totalIngresos = 0;
    private double totalImpuestos = 0;
    private Map<String, Double> recaudacionPorCategoria = new LinkedHashMap<>();

    public EstudioContable(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    // Procesa cualquier mezcla de trabajadores: solo conoce el tipo abstracto
    public double procesarLiquidaciones(List<Trabajador> trabajadores) {
        double recaudacion = 0;
        for (Trabajador t : trabajadores) {
            double impuesto = t.calcularImpuesto(); // cada objeto aplica su fórmula

            System.out.println(t);
            System.out.println("   Ingreso mensual: $" + fmt(t.getIngresoMensual()) +
                    " | Impuesto: $" + fmt(impuesto) +
                    " | Neto: $" + fmt(t.calcularIngresoNeto()) +
                    " | Alícuota efectiva: " + String.format("%.2f%%", t.calcularAlicuotaEfectiva()));
            System.out.println("   Regla: " + t.getReglaAplicada());
            System.out.println();

            recaudacion += impuesto;
            totalImpuestos += impuesto;
            totalIngresos += t.getIngresoMensual();
            procesados++;
            recaudacionPorCategoria.merge(t.getCategoria(), impuesto, Double::sum);
        }
        return recaudacion;
    }

    public void mostrarResumen() {
        System.out.println("=== RESUMEN FINANCIERO ===");
        System.out.println("Trabajadores procesados: " + procesados);
        System.out.println("Ingresos mensuales totales: $" + fmt(totalIngresos));
        System.out.println("Recaudación total de impuestos: $" + fmt(totalImpuestos));
        System.out.println("Ingreso neto total: $" + fmt(totalIngresos - totalImpuestos));
        double alicuotaGlobal = totalIngresos == 0 ? 0 : totalImpuestos / totalIngresos * 100;
        System.out.println("Alícuota efectiva global: " + String.format("%.2f%%", alicuotaGlobal));
        System.out.println("Recaudación por categoría:");
        for (Map.Entry<String, Double> e : recaudacionPorCategoria.entrySet()) {
            System.out.println("   - " + e.getKey() + ": $" + fmt(e.getValue()));
        }
    }

    private String fmt(double valor) {
        return String.format("%.2f", valor);
    }
}