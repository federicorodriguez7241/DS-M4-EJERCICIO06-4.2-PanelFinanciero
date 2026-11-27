public class TablaConversion implements Observador {
    private final double montoBaseOperacion;

    public TablaConversion(double montoBaseOperacion) {
        this.montoBaseOperacion = montoBaseOperacion;
    }

    @Override
    public void actualizar(CotizacionDivisa cotizacion) {
        double totalConvertido = montoBaseOperacion * cotizacion.getValorActual();
        System.out.println("[Tabla Conversion] " + String.format("%.2f", montoBaseOperacion) + " "
                + cotizacion.getCodigoDivisa() + " equivalen a $" + String.format("%.2f", totalConvertido)
                + " (Tipo cambio: $" + String.format("%.2f", cotizacion.getValorActual()) + ")");
    }
}