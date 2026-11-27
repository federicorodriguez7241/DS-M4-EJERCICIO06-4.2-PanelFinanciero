import java.util.ArrayList;
import java.util.List;

public class MonitorDivisa implements SujetoObservable {
    private final String codigoDivisa;
    private final String nombreDivisa;
    private double valorAnterior;
    private double valorActual;
    private CotizacionDivisa ultimaCotizacion;
    private final List<Observador> observadores;

    public MonitorDivisa(String codigoDivisa, String nombreDivisa, double valorInicial) {
        this.codigoDivisa = codigoDivisa.trim().toUpperCase();
        this.nombreDivisa = nombreDivisa;
        this.valorAnterior = valorInicial;
        this.valorActual = valorInicial;
        this.ultimaCotizacion = new CotizacionDivisa(this.codigoDivisa, nombreDivisa, valorInicial, valorInicial, 0.0);
        this.observadores = new ArrayList<>();
    }

    public String getCodigoDivisa() { return codigoDivisa; }
    public double getValorActual() { return valorActual; }

    @Override
    public void registrarObservador(Observador observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void eliminarObservador(Observador observador) {
        if (observador != null) {
            observadores.remove(observador);
        }
    }

    @Override
    public void notificarObservadores() {
        // copia defensiva para prevenir errores ante altas o bajas simultaneas durante la notificacion
        List<Observador> copiaSegura = new ArrayList<>(observadores);
        for (Observador panel : copiaSegura) {
            panel.actualizar(ultimaCotizacion);
        }
    }

    public void actualizarCotizacion(double nuevoValor) {
        if (nuevoValor <= 0) {
            System.out.println("\n[Mercado Cambiario] Error: La cotizacion de " + codigoDivisa + " debe ser mayor a cero.");
            return;
        }
        if (nuevoValor == this.valorActual) {
            return;
        }

        this.valorAnterior = this.valorActual;
        this.valorActual = nuevoValor;
        double diferenciaPorcentual = ((valorActual - valorAnterior) / valorAnterior) * 100.0;

        this.ultimaCotizacion = new CotizacionDivisa(
                codigoDivisa, nombreDivisa, valorAnterior, valorActual, diferenciaPorcentual
        );

        System.out.println("\n[Mesa de Cambio - " + codigoDivisa + " (" + nombreDivisa + ")] Nueva cotizacion: $"
                + String.format("%.2f", valorActual)
                + " | Variacion ciclo: " + String.format("%+.2f", diferenciaPorcentual) + "%");

        notificarObservadores();
    }
}
