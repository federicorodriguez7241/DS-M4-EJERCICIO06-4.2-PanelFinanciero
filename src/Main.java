public class Main {
    public static void main(String[] args) {

        // 1. Creamos los monitores observables para Dolar y Euro
        MonitorDivisa dolar = new MonitorDivisa("USD", "Dolar Estadounidense", 1050.00);
        MonitorDivisa euro = new MonitorDivisa("EUR", "Euro", 1140.00);

        // 2. Instanciamos las herramientas visuales del operador
        Observador grafico = new GraficoTendencia("Tiempo Real");
        Observador tabla = new TablaConversion(100.0); // calcula conversion sobre 100 unidades
        Observador alarmaDolar = new AlarmaLimite(1020.00, 1120.00);

        // 3. Suscribimos los paneles correspondientes a cada divisa
        dolar.registrarObservador(grafico);
        dolar.registrarObservador(tabla);
        dolar.registrarObservador(alarmaDolar);

        euro.registrarObservador(grafico);
        euro.registrarObservador(tabla);

        // Simulacion A: Suba moderada del Dolar (+2.00%) -> actualiza grafico, tabla y alarma dentro de rango
        dolar.actualizarCotizacion(1071.00);

        // Simulacion B: Suba del Dolar que supera el techo de $1120.00 (+5.00%) -> dispara alerta de limite
        dolar.actualizarCotizacion(1124.55);

        // Simulacion C: Fluctuacion del Euro (-2.00%) -> actualiza solo los paneles suscritos al Euro
        euro.actualizarCotizacion(1117.20);

        // Simulacion D: El operador cierra el grafico de tendencia para el Dolar y llega nueva cotizacion
        System.out.println("\n--- Desvinculando Grafico de Tendencia del monitor USD ---");
        dolar.eliminarObservador(grafico);

        dolar.actualizarCotizacion(1102.06);
    }
}