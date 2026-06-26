package com.ebac.biblioteca;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String nombre;
    private String email;
    private String password;
    private List<Book> librosPrestados = new ArrayList<>();
}
