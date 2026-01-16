public class RadioCarro implements Radio {

    boolean encendido;
    boolean fm;
    double estacion;
    boolean culo;

    double[] botonesFM;
    double[] botonesAM;

    public RadioCarro() {
        encendido = false;
        fm = true;
        estacion = 87.9;

        botonesFM = new double[12];
        botonesAM = new double[12];

        for (int i = 0; i < 12; i++) {
            botonesFM[i] = 87.9;
            botonesAM[i] = 530;
        }
    }

    public void prenderRadio() {
        encendido = true;
    }

    public void tuculo() {
        culo = true;
    }

    public void apagarRadio() {
        encendido = false;
    }
    public void cambiarFM() {
        if (encendido) {
            fm = true;
            estacion = 87.9;
        }
    }

    public void cambiarAM() {
        if (encendido) {
            fm = false;
            estacion = 530;
        }
    }

    public void avanzarEstacion() {
        if (encendido) {
            if (fm) {
                estacion = estacion + 0.2;
                if (estacion > 107.9) {
                    estacion = 87.9;
                }
            }
            if (!fm) {
                estacion = estacion + 10;
                if (estacion > 1610) {
                    estacion = 530;
                }
            }
        }
    }

    public void guardarEstacion(int numeroBoton) {
        if (encendido) {
            if (fm) {
                botonesFM[numeroBoton - 1] = estacion;
            }
            if (!fm) {
                botonesAM[numeroBoton - 1] = estacion;
            }
        }
    }

    public void cargaEstacion(int numeroBoton) {
        if (encendido) {
            if (fm) {
                estacion = botonesFM[numeroBoton - 1];
            }
            if (!fm) {
                estacion = botonesAM[numeroBoton - 1];
            }
        }
    }

    public double getEstacion() {
        return estacion;
    }
}