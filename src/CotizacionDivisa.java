public class CotizacionDivisa {
    private final String codigoDivisa;
    private final String nombreDivisa;
    private final double valorAnterior;
    private final double valorActual;
    private final double variacionPorcentual;

    public CotizacionDivisa(String codigoDivisa, String nombreDivisa, double valorAnterior,
                            double valorActual, double variacionPorcentual) {
        this.codigoDivisa = codigoDivisa;
        this.nombreDivisa = nombreDivisa;
        this.valorAnterior = valorAnterior;
        this.valorActual = valorActual;
        this.variacionPorcentual = variacionPorcentual;
    }

    public String getCodigoDivisa() { return codigoDivisa; }
    public String getNombreDivisa() { return nombreDivisa; }
    public double getValorAnterior() { return valorAnterior; }
    public double getValorActual() { return valorActual; }
    public double getVariacionPorcentual() { return variacionPorcentual; }
}