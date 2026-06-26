package com.ebac.negocio.exepciones;

public class AutorNoEncontradoException extends RuntimeException{
    public AutorNoEncontradoException(String mensaje){
        super(mensaje);
    }
}
