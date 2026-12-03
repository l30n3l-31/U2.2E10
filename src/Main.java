public class Main {
    public static void main(String[] args) {
        TorreControl torre = new TorreControl("El Plumerillo");
        Avion vuelo1 = new Avion("AR1402", "Aerolíneas Argentinas", "En vuelo");
        Avion vuelo2 = new Avion("FO5110", "Flybondi", "En vuelo");

        vuelo1.solicitarAterrizaje(torre);
        vuelo2.solicitarAterrizaje(torre); // Denegado por pista ocupada
        torre.liberarPista();
        vuelo2.solicitarAterrizaje(torre); // Autorizado
    }
}