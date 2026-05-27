package com.krakedev.Exepciones;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestExcepciones {
    private static final Logger log = LoggerFactory.getLogger(TestExcepciones.class);

    @Test
    public void probar() {
        String nombre = "Maria";
        String apellido = "Gomez";
        String telefono = "0981234567";

        try {
            ValidarContacto.validarTelefono(telefono);
            GuardarContacto.guardar(nombre, apellido, telefono);
            LeerContacto.leer();
            log.info("Todo salio bien");
        } catch (IllegalArgumentException e) {
            log.error("Telefono invalido", e);
        }
    }
}