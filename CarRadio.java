/**
Implementación de un radio
* @author Daniel Hernandez, Ivan Roblero, Maria Marroquin
* @version 1.0
*/
public class CarRadio implements IRadio {
    private static final double AM_MINIMO = 530.0;
    private static final double AM_MAXIMO = 1610.0;
    private static final double AM_PASO = 10.0;

    private static final double FM_MINIMO = 87.9;
    private static final double FM_MAXIMO = 107.9;
    private static final double FM_PASO = 0.2;

    private static final int NUM_BOTONES = 12;

    private boolean encendido;
    private boolean esAM;
    private double frecuencia;
    private double[] botonesMemoria;

    //El radio inicia apagado en fm
    public CarRadio() {
        this.encendido = false;
        this.esAM = false; 
        this.frecuencia = FM_MINIMO;
        this.botonesMemoria = new double[NUM_BOTONES];

        for (int i = 0; i < NUM_BOTONES; i++) {
            botonesMemoria[i] = -1;
        }
    }

    @Override
    public void encender() {
        this.encendido = true;
    }

    @Override
    public void apagar() {
        this.encendido = false;
    }

    @Override
    public boolean estaEncendido() {
        return this.encendido;
    }

    @Override
    public void cambiarBanda() {
        if (!encendido) {
            return; 
        }

        esAM = !esAM;

        // Reinicia a la frecuencia mínima de la nueva banda
        if (esAM) {
            frecuencia = AM_MINIMO;
        } else {
            frecuencia = FM_MINIMO;
        }
    }

    @Override
    public String obtenerBanda() {
        return esAM ? "AM" : "FM";
    }

    @Override
    public void avanzarFrecuencia() {
        if (!encendido) {
            return; 
        }

        if (esAM) {
            frecuencia += AM_PASO;
            if (frecuencia > AM_MAXIMO) {
                frecuencia = AM_MINIMO; // Vuelve al inicio
            }
        } else {
            frecuencia += FM_PASO;
            // Redondea para evitar errores de decimales
            frecuencia = Math.round(frecuencia * 10.0) / 10.0;
            if (frecuencia > FM_MAXIMO) {
                frecuencia = FM_MINIMO; // Vuelve al inicio
            }
        }
    }

    @Override
    public double obtenerFrecuencia() {
        return frecuencia;
    }

    @Override
    public boolean guardarEnBoton(int boton) {
        if (!encendido) {
            return false; 
        }

        if (boton < 1 || boton > NUM_BOTONES) {
            return false; 
        }

        botonesMemoria[boton - 1] = frecuencia;
        return true;
    }

    @Override
    public boolean seleccionarBoton(int boton) {
        if (!encendido) {
            return false;
        }

        if (boton < 1 || boton > NUM_BOTONES) {
            return false; 
        }

        double frecuenciaGuardada = botonesMemoria[boton - 1];

        if (frecuenciaGuardada == -1) {
            return false; 
        }

        // Determina si la frecuencia guardada es AM O FM
        if (frecuenciaGuardada >= AM_MINIMO && frecuenciaGuardada <= AM_MAXIMO) {
            esAM = true;
        } else {
            esAM = false;
        }

        frecuencia = frecuenciaGuardada;
        return true;
    }

    @Override
    public double obtenerFrecuenciaBoton(int boton) {
        if (boton < 1 || boton > NUM_BOTONES) {
            return -1; // boton invalido
        }

        return botonesMemoria[boton - 1];
    }
}

