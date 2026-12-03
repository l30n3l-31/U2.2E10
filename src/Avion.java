public class Avion {
    private String codigoVuelo;
    private String aerolinea;
    private String estadoVuelo;

    public Avion(String codigoVuelo, String aerolinea, String estadoVuelo) {
        this.codigoVuelo = codigoVuelo;
        this.aerolinea = aerolinea;
        this.estadoVuelo = estadoVuelo;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public String getAerolinea() {
        return aerolinea;
    }

    public String getEstadoVuelo() {
        return estadoVuelo;
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estadoVuelo = nuevoEstado;
        System.out.println("[Avión " + codigoVuelo + "] Nuevo estado: " + estadoVuelo);
    }

    public void solicitarAterrizaje(TorreControl torre) {
        System.out.println("[Avión " + codigoVuelo + " - " + aerolinea + "] Solicitando autorización de aterrizaje...");
        torre.autorizarAterrizaje(this);
    }
}