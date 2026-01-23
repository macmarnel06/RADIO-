/*
Interfaz del radio
* @author Daniel Hernandez, Ivan Roblero, Maria Marroquin
* @version 1.0
*/
public interface IRadio {
    
    void encender();

    void apagar();

    /**
     * @return true si el radio está encendido, false en caso contrario
     */
    boolean estaEncendido();

    void cambiarBanda();

    /**
     * @return AM O FM 
     */
    String obtenerBanda();

 
    void avanzarFrecuencia();

    /**
     * @return la frecuencia actual como double
     */
    double obtenerFrecuencia();

    /**
     * @param boton número de BOTON 
     * @return true si se guardo exitosamente, false si el boton es invalido
     */
    boolean guardarEnBoton(int boton);

    /**
     * @param boton numero de boton
     * @return true si el boton tiene una emisora guardada, false en caso contrario
     */
    boolean seleccionarBoton(int boton);

    /**

     * @param boton numero de boton
     * @return la frecuencia guardada en el boton, o -1 si no hay emisora 
     */
    double obtenerFrecuenciaBoton(int boton);
}
