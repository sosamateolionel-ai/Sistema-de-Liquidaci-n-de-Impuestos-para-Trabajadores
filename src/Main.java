import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Trabajador> nomina = new ArrayList<>();
        nomina.add(new EmpleadoRelacionDependencia("Laura Gómez", "27-11111111-1", 1200000));
        nomina.add(new EmpleadoRelacionDependencia("Carlos Pérez", "20-22222222-2", 2000000));
        nomina.add(new Autonomo("Marta Díaz", "27-33333333-3", 1800000, 600000));
        nomina.add(new Autonomo("Julián Torres", "20-44444444-4", 500000, 700000));
        nomina.add(new DirectorEmpresa("Ricardo Sosa", "20-55555555-5", 5000000, "Director Financiero"));

        EstudioContable estudio = new EstudioContable("Estudio Contable Delta");

        System.out.println("=== LIQUIDACIÓN DE IMPUESTOS - " + estudio.getNombre() + " ===\n");
        estudio.procesarLiquidaciones(nomina);
        estudio.mostrarResumen();
    }
}