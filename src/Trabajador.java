public abstract class Trabajador {
    protected String nombre;
    protected String cuil;

    public Trabajador(String nombre, String cuil) {
        this.nombre = nombre;
        this.cuil = cuil;
    }

    public String getNombre() { return nombre; }
    public String getCuil() { return cuil; }

    // Cada categoría contractual aplica su propia fórmula
    public abstract double calcularImpuesto();

    public abstract double getIngresoMensual();
    public abstract String getCategoria();
    public abstract String getReglaAplicada();

    // Métodos que se apoyan en los abstractos: funcionan igual para todas las subclases
    public double calcularIngresoNeto() {
        return getIngresoMensual() - calcularImpuesto();
    }

    public double calcularAlicuotaEfectiva() {
        double ingreso = getIngresoMensual();
        return ingreso == 0 ? 0 : calcularImpuesto() / ingreso * 100;
    }

    protected static String dinero(double monto) {
        return "$" + String.format("%.2f", monto);
    }

    @Override
    public String toString() {
        return "[" + getCategoria() + "] " + nombre + " | CUIL: " + cuil;
    }
}