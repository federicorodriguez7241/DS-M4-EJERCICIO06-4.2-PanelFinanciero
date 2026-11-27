Diseño de Software - Módulo 4
Ejercitación 4.E.2 - Patrón Observer
Ejercicio 6: Panel Financiero de Variación de Divisas
Contexto del problema:
Una plataforma de cambio de moneda procesa la cotización fluctuante del dólar y el euro en tiempo real, alimentando simultáneamente a diferentes herramientas de visualización para los operadores (gráficos de tendencia, tablas de conversión y alarmas de límite).

Objetivo de aprendizaje:
Manejar la propagación eficiente de datos numéricos frecuentes mediante un punto centralizado de notificación basada en eventos.

Requisitos funcionales:

Actualizar el valor de cotización de una divisa específica y calcular su diferencia porcentual respecto al ciclo anterior.

Enviar la nueva estructura de datos de cotización a todos los paneles de inversores suscritos de manera inmediata.

Restricciones técnicas:

Los paneles observadores deben recibir el objeto de cotización actualizado o los parámetros necesarios para redibujar sus interfaces sin sobrecargar los recursos del sistema.

La gestión de la lista de suscriptores debe prevenir errores ante modificaciones simultáneas durante el proceso de notificación.
***
# Lógica y Funcionamiento del Programa:
Para resolver este ejercicio apliqué el patrón Observer junto con un objeto de transferencia inmutable (CotizacionDivisa), permitiendo propagar fluctuaciones cambiarias hacia múltiples paneles visuales de forma liviana y segura.

- Clase CotizacionDivisa: Encapsula de forma inmutable los datos de cada actualización (código, nombre, valor anterior, valor actual y variación porcentual). Al crearse una sola vez por actualización y compartirse entre todos los oyentes, evita instanciar múltiples objetos por observador y reduce la carga de memoria.

- Interfaz Observador: Define el contrato común actualizar(CotizacionDivisa cotizacion) mediante el cual cada herramienta visual recibe los datos actualizados de la divisa.

- Interfaz SujetoObservable: Establece los métodos registrarObservador(), eliminarObservador() y notificarObservadores() para administrar las suscripciones activas.

- Clase MonitorDivisa: Implementa SujetoObservable para una moneda específica. Su método actualizarCotizacion() calcula la variación porcentual respecto al valor previo, construye el objeto CotizacionDivisa y recorre una copia defensiva de su lista (new ArrayList<>(observadores)) para evitar fallos si algún panel se desuscribe durante la notificación.

- Clases GraficoTendencia, TablaConversion y AlarmaLimite: Son los observadores concretos. Cada uno utiliza los datos de CotizacionDivisa según su función: el gráfico indica la tendencia alcista o bajista, la tabla recalcula el monto convertido y la alarma verifica si la cotización perforó el piso o superó el techo configurado.

- Clase Main: En la prueba instancié monitores independientes para el dólar y el euro, suscribí las distintas herramientas de visualización, simulé variaciones de cotización y finalmente desuscribí uno de los paneles para verificar que deja de recibir actualizaciones.
***
# Ejecucion por consola
![Ejercicio6.png](Ejercicio6.png)