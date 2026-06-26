package com.ebac.negocio;

import com.ebac.biblioteca.Author;
import com.ebac.biblioteca.Book;
import com.ebac.biblioteca.User;
import com.ebac.negocio.exepciones.AutorNoEncontradoException;
import com.ebac.negocio.exepciones.DuplicadoException;
import com.ebac.negocio.exepciones.LibroNoDisponibleException;
import com.ebac.negocio.exepciones.UsuarioNoRegistradoException;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Author> authors = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    // ==================== OPERACIONES CRUD ====================

    /** Agrega un elemento a la lista. Lanza DuplicadoException si ya existe */
    public <T> void add(List<T> lista, T elemento) {
        if (lista.contains(elemento)) {
            throw new DuplicadoException("El elemento ya existe");
        }
        lista.add(elemento);
    }

    /** Obtiene un elemento de la lista por referencia */
    public <T> T get(List<T> lista, T elemento) {
        int index = lista.indexOf(elemento);
        if (index != -1) {
            return lista.get(index);
        }
        return null;
    }

    /** Elimina un elemento de la lista */
    public <T> void remove(List<T> lista, T elemento) {
        lista.remove(elemento);
    }

    /** Reemplaza oldElemento por newElemento en la lista */
    public <T> void update(List<T> lista, T oldElemento, T newElemento) {
        int index = lista.indexOf(oldElemento);
        if (index != -1) {
            lista.set(index, newElemento);
        }
    }

    // ==================== BÚSQUEDAS ====================

    /** Filtra libros por nombre del autor */
    public List<Book> buscarLibrosPorAutor(String autor) {
        return books.stream()
                .filter(book -> book.getAutor().equals(autor))
                .collect(Collectors.toList());
    }

    /** Filtra libros por año de publicación */
    public List<Book> buscarLibrosPorAnio(int anioPublicacion) {
        return books.stream()
                .filter(book -> book.getAnoPublicacion() == anioPublicacion)
                .collect(Collectors.toList());
    }

    /** Busca un usuario por email. Lanza UsuarioNoRegistradoException si no existe */
    public User buscarUsuarioPorEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .orElseThrow(() -> new UsuarioNoRegistradoException("Usuario no registrado: " + email));
    }

    /** Busca un autor por nombre. Lanza AutorNoEncontradoException si no existe */
    public Author buscarAutorPorNombre(String nombre) {
        return authors.stream()
                .filter(author -> author.getNombre().equals(nombre))
                .findFirst()
                .orElseThrow(() -> new AutorNoEncontradoException("Autor no encontrado: " + nombre));
    }

    /** Busca un libro por título. Lanza LibroNoDisponibleException si no existe */
    public Book buscarLibroPorTitulo(String titulo) {
        return books.stream()
                .filter(book -> book.getTitulo().equals(titulo))
                .findFirst()
                .orElseThrow(() -> new LibroNoDisponibleException("Libro no encontrado: " + titulo));
    }

    // ==================== LIBROS PRESTADOS ====================

    /** Retorna la lista de libros prestados de un usuario */
    public List<Book> filtrarLibrosPrestadosDeUsuario(User user) {
        return user.getLibrosPrestados();
    }
}