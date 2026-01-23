import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
Pruebas de JUnit para la clase CarRadio.
* @author Daniel Hernandez, Ivan Roblero, Maria Marroquin
* @version 1.0
*/
public class CarRadioTest {

    private CarRadio radio;

    @Before
    public void setUp() {
        radio = new CarRadio();
    }

    //Prueba 1: Prueba encender y apagar el radio
    @Test
    public void testEncenderApagar() {
        assertFalse("El radio debe iniciar apagado", radio.estaEncendido());

        radio.encender();
        assertTrue("El radio debe estar encendido después de encender()", radio.estaEncendido());

        radio.apagar();
        assertFalse("El radio debe estar apagado después de apagar()", radio.estaEncendido());
    }

   
     //Prueba 2: Verifica que el radio cambia entre am y fm correctamente y que la frecuencia se reinicia al minimo de la nueva banda
    @Test
    public void testCambiarBanda() {
        radio.encender();

        assertEquals("El radio debe iniciar en banda FM", "FM", radio.obtenerBanda());
        assertEquals("La frecuencia FM inicial debe ser 87.9", 87.9, radio.obtenerFrecuencia(), 0.01);

        radio.cambiarBanda();
        assertEquals("Después de cambiar, debe estar en banda AM", "AM", radio.obtenerBanda());
        assertEquals("La frecuencia AM debe reiniciarse a 530", 530.0, radio.obtenerFrecuencia(), 0.01);

        radio.cambiarBanda();
        assertEquals("Después del segundo cambio, debe estar en banda FM", "FM", radio.obtenerBanda());
        assertEquals("La frecuencia FM debe reiniciarse a 87.9", 87.9, radio.obtenerFrecuencia(), 0.01);
    }

    
     //Prueba 3:Verifica que las frecuencias avanzan correctamente y se envuelven al llegar al final 
    @Test
    public void testAvanzarFrecuencia() {
        radio.encender();

        assertEquals("Frecuencia FM inicial", 87.9, radio.obtenerFrecuencia(), 0.01);

        radio.avanzarFrecuencia();
        assertEquals("Frecuencia FM después de un avance", 88.1, radio.obtenerFrecuencia(), 0.01);

        radio.avanzarFrecuencia();
        assertEquals("Frecuencia FM después de dos avances", 88.3, radio.obtenerFrecuencia(), 0.01);

        radio.cambiarBanda();
        assertEquals("Frecuencia AM inicial", 530.0, radio.obtenerFrecuencia(), 0.01);

        radio.avanzarFrecuencia();
        assertEquals("Frecuencia AM después de un avance", 540.0, radio.obtenerFrecuencia(), 0.01);

        radio.avanzarFrecuencia();
        assertEquals("Frecuencia AM después de dos avances", 550.0, radio.obtenerFrecuencia(), 0.01);
    }

    //Prueba 4: Verifica que al avanzar despues de la frecuencia FM máxima el dial se envuelve de vuelta al minimo
    @Test
    public void testEnvolvimientoFrecuenciaFM() {
        radio.encender();
        // fm va desde 87.9 hasta 107.9 en pasos de 0.2
        // Eso es (107.9 - 87.9) / 0.2 = 100 pasos
        for (int i = 0; i < 100; i++) {
            radio.avanzarFrecuencia();
        }

        assertEquals("Debe estar en la frecuencia FM máxima", 107.9, radio.obtenerFrecuencia(), 0.01);

        radio.avanzarFrecuencia();
        assertEquals("Debe envolverse a la frecuencia FM mínima", 87.9, radio.obtenerFrecuencia(), 0.01);
    }

    //Prueba 5: Verifica que al avanzar despues de la frecuencia AM máxima el dial se envuelve de vuelta al minimo
    @Test
    public void testEnvolvimientoFrecuenciaAM() {
        radio.encender();
        radio.cambiarBanda(); 

        // AM va desde 530 hasta 1610 en pasos de 10
        // Eso es (1610 - 530) / 10 = 108 pasos
        for (int i = 0; i < 108; i++) {
            radio.avanzarFrecuencia();
        }

        assertEquals("Debe estar en la frecuencia AM máxima", 1610.0, radio.obtenerFrecuencia(), 0.01);

        radio.avanzarFrecuencia();
        assertEquals("Debe envolverse a la frecuencia AM mínima", 530.0, radio.obtenerFrecuencia(), 0.01);
    }

   //Prueba 6: Verifica que las frecuencias pueden guardarse en botones y recuperarse correctamente
    @Test
    public void testBotonesPresintonizados() {
        radio.encender();

       
        assertTrue("Debe guardar exitosamente en el botón 1", radio.guardarEnBoton(1));
        assertEquals("El botón 1 debe tener la frecuencia 87.9", 87.9, radio.obtenerFrecuenciaBoton(1), 0.01);
       
        radio.avanzarFrecuencia();
        radio.avanzarFrecuencia();
        assertEquals("La frecuencia actual debe ser 88.3", 88.3, radio.obtenerFrecuencia(), 0.01);
        assertTrue("Debe guardar exitosamente en el botón 2", radio.guardarEnBoton(2));
        
        radio.cambiarBanda();
        radio.avanzarFrecuencia();
        radio.avanzarFrecuencia();
        assertEquals("La frecuencia actual debe ser 550", 550.0, radio.obtenerFrecuencia(), 0.01);
        assertTrue("Debe guardar exitosamente en el botón 3", radio.guardarEnBoton(3));

        assertTrue("Debe seleccionar exitosamente el botón 1", radio.seleccionarBoton(1));
        assertEquals("Debe estar en banda FM", "FM", radio.obtenerBanda());
        assertEquals("Debe estar sintonizado en 87.9", 87.9, radio.obtenerFrecuencia(), 0.01);

        assertTrue("Debe seleccionar exitosamente el botón 3", radio.seleccionarBoton(3));
        assertEquals("Debe estar en banda AM", "AM", radio.obtenerBanda());
        assertEquals("Debe estar sintonizado en 550", 550.0, radio.obtenerFrecuencia(), 0.01);
    }

    
    //Prueba 7: Prueba operaciones de botones de memoria inválidos. 
    @Test
    public void testBotonesInvalidos() {
        radio.encender();

        // Prueba numeros invalidos para guardar
        assertFalse("Debe rechazar el botón 0", radio.guardarEnBoton(0));
        assertFalse("Debe rechazar el botón 13", radio.guardarEnBoton(13));
        assertFalse("Debe rechazar botón negativo", radio.guardarEnBoton(-1));

        // Probar seleccionar boton sin nada
        assertFalse("Debe fallar al seleccionar botón vacío", radio.seleccionarBoton(5));
        assertEquals("El botón vacío debe retornar -1", -1.0, radio.obtenerFrecuenciaBoton(5), 0.01);

        // Prueba numeros invalidos para seleccionar
        assertFalse("Debe rechazar el botón 0 para selección", radio.seleccionarBoton(0));
        assertFalse("Debe rechazar el botón 13 para selección", radio.seleccionarBoton(13));
    }

    
    //Prueba 8: Prueba operaciones del radio cuando está apagado.
    @Test
    public void testOperacionesApagado() {
        assertFalse("El radio debe estar apagado", radio.estaEncendido());

        assertFalse("No debe guardar cuando el radio está apagado", radio.guardarEnBoton(1));

        assertFalse("No debe seleccionar cuando el radio está apagado", radio.seleccionarBoton(1));

        radio.encender();
        radio.guardarEnBoton(1);
        radio.apagar();

        assertFalse("No debe seleccionar cuando el radio está apagado", radio.seleccionarBoton(1));
    }

    //Prueba 9: Prueba guardar y seleccionar en todos los botones
    @Test
    public void testTodosLosBotones() {
        radio.encender();

        // Guardar en todos los 12 botones
        for (int i = 1; i <= 12; i++) {
            // Avanzar frecuencia para obtener valores diferentes
            for (int j = 0; j < i; j++) {
                radio.avanzarFrecuencia();
            }
            assertTrue("Debe guardar en el botón " + i, radio.guardarEnBoton(i));
            assertNotEquals("El botón " + i + " debe tener una frecuencia guardada",
                    -1.0, radio.obtenerFrecuenciaBoton(i), 0.01);
        }
        for (int i = 1; i <= 12; i++) {
            assertTrue("Debe seleccionar el botón " + i, radio.seleccionarBoton(i));
        }
    }
}
