package com.ebac.biblioteca;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Author {
    private String nombre;
    private String apellido;
    private String biografia;
    private List<Book> librosPublicados  = new ArrayList<>();
}
