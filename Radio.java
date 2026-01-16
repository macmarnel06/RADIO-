public interface Radio {

    void prenderRadio();
    void apagarRadio();

    void cambiarFM();
    void cambiarAM();

    void avanzarEstacion();

    void guardarEstacion(int numeroBoton);
    void cargaEstacion(int numeroBoton);
}
