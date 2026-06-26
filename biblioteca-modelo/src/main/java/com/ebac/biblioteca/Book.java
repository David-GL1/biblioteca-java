package com.ebac.biblioteca;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private String titulo;
    private String autor;
    private int anoPublicacion;
    private String isbn;
}
