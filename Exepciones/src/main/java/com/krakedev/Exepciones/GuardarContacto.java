package com.krakedev.Exepciones;

import java.io.FileWriter;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GuardarContacto {
    private static final Logger log = LoggerFactory.getLogger(GuardarContacto.class);

    public static void guardar(String nombre, String apellido, String telefono) {
        FileWriter escritor = null;
        try {
            escritor = new FileWriter("src/test/java/com/krakedev/Exepciones/contactos.txt", true);
            escritor.write("Nombre: " + nombre + "\n");
            escritor.write("Apellido: " + apellido + "\n");
            escritor.write("Telefono: " + telefono + "\n");
            log.info("Contacto guardado exitosamente");
        } catch (IOException e) {
            log.error("Error al guardar", e);
        } finally {
            if (escritor != null) {
                try {
                    escritor.close();
                } catch (IOException e) {
                    log.error("Error al cerrar", e);
                }
            }
        }
    }
}