package com.ebac.negocio.exepciones;

public class DuplicadoException extends RuntimeException{
    public DuplicadoException(String mensaje) {
        super(mensaje);
    }
}
