package com.krakedev.Exepciones;

public class ValidarContacto {

    public static void validarTelefono(String telefono) throws IllegalArgumentException {
        if (telefono == null || telefono.length() != 10) {
            throw new IllegalArgumentException("Mensaje del error");
        }
    }
}