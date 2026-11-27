public class GraficoTendencia implements Observador {
    private final String intervalo;

    public GraficoTendencia(String intervalo) {
        this.intervalo = intervalo;
    }

    @Override
    public void actualizar(CotizacionDivisa cotizacion) {
        String direccion = cotizacion.getVariacionPorcentual() >= 0 ? "ALCISTA (^)" : "BAJISTA (v)";
        System.out.println("[Grafico Tendencia - " + intervalo + "] " + cotizacion.getCodigoDivisa()
                + " -> $" + String.format("%.2f", cotizacion.getValorActual())
                + " (" + String.format("%+.2f", cotizacion.getVariacionPorcentual()) + "%) | " + direccion);
    }
}