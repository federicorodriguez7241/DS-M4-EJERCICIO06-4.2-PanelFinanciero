public class AlarmaLimite implements Observador {
    private final double limiteInferior;
    private final double limiteSuperior;

    public AlarmaLimite(double limiteInferior, double limiteSuperior) {
        this.limiteInferior = limiteInferior;
        this.limiteSuperior = limiteSuperior;
    }

    @Override
    public void actualizar(CotizacionDivisa cotizacion) {
        double actual = cotizacion.getValorActual();
        if (actual >= limiteSuperior) {
            System.out.println("[ALARMA DE LIMITE] " + cotizacion.getCodigoDivisa() + " supero el techo configurado de $"
                    + String.format("%.2f", limiteSuperior) + " (Valor actual: $" + String.format("%.2f", actual) + ").");
        } else if (actual <= limiteInferior) {
            System.out.println("[ALARMA DE LIMITE] " + cotizacion.getCodigoDivisa() + " perforo el piso configurado de $"
                    + String.format("%.2f", limiteInferior) + " (Valor actual: $" + String.format("%.2f", actual) + ").");
        } else {
            System.out.println("[Alarma Limite] " + cotizacion.getCodigoDivisa() + " operando dentro de banda ($"
                    + String.format("%.2f", limiteInferior) + " - $" + String.format("%.2f", limiteSuperior) + ").");
        }
    }
}