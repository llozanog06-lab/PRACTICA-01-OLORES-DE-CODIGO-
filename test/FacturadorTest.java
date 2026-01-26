import jdk.jfr.Timestamp;
import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.io.PrintStream;
import java.io.ByteArrayOutputStream;

public class FacturadorTest{

    @Test
    @DisplayName ("Test constructor valido")
    public void testConstructorValido() {
        Facturador facturador = new Facturador();
        assertNotNull(facturador, "El constructor devuelve null");
    }

    @Test
    @DisplayName("Test byte array output stream")
    void testFacturaCompleta() throws Exception{
        //Guardamos la salida estándar original
        PrintStream originalOut = System.out;

        //Capturamos la salida por consola
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream salidaTest = new PrintStream(baos);
        System.setOut(salidaTest);

        try {
                Facturador.main(null);
        } catch (Exception e) {
                fail("Excepción inesperada.");
        }

        System.setOut(originalOut);
        assertTrue(baos.toString().contains("FACTURA DE ACTUACIONES"), "La salida no contiene la cabecera esperada....");
        assertTrue(baos.toString().contains("Ayuntamiento de Badajoz"), "La salida no contiene la cabecera esperada....");
        assertTrue(baos.toString().contains("BASE IMPONIBLE: 72800.0 euros"), "La salida no contiene la cabecera esperada....");
        assertTrue(baos.toString().contains("IVA (21%): 15288,00 euros"), "La salida no contiene la cabecera esperada....");
        assertTrue(baos.toString().contains("TOTAL FACTURA: 88088,00 euros"), "La salida no contiene la cabecera esperada....");
        assertTrue(baos.toString().contains("Créditos obtenidos: 4108"), "La salida no contiene la cabecera esperada....");
    }

}