public class TorreControl {
    private String nombreAeropuerto;
    private boolean pistaLibre;

    public TorreControl(String nombreAeropuerto) {
        this.nombreAeropuerto = nombreAeropuerto;
        this.pistaLibre = true;
    }

    public boolean autorizarAterrizaje(Avion avion) {
        if (avion == null) {
            return false;
        }
        if (!pistaLibre) {
            System.out.println("[Torre " + nombreAeropuerto + "] Aterrizaje DENEGADO para "
                    + avion.getCodigoVuelo() + ": pista ocupada.");
            return false;
        }
        pistaLibre = false;
        System.out.println("[Torre " + nombreAeropuerto + "] Aterrizaje AUTORIZADO para "
                + avion.getCodigoVuelo() + ".");
        avion.cambiarEstado("Aterrizando");
        return true;
    }

    public void liberarPista() {
        pistaLibre = true;
        System.out.println("[Torre " + nombreAeropuerto + "] Pista libre nuevamente.");
    }
}