package com.ebac.negocio.exepciones;

public class LibroNoDisponibleException  extends RuntimeException{
    public LibroNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
