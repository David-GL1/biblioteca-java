package com.ebac.negocio;

import com.ebac.biblioteca.Author;
import com.ebac.biblioteca.Book;
import com.ebac.biblioteca.User;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.List;

public class LibraryTest {

    private Library library;
    private Book libro;
    private Author autor;
    private User usuario;

    @org.junit.Before
    public void setUp() throws Exception {
        library = new Library();
        libro = new Book("Harry Potter", "J.K.", 1997, "978-0-74-753269-9");
        autor = new Author("J.K.", "Rowling", "Escritora británica", new ArrayList<>());
        usuario = new User("Angel", "angel@email.com", "password123", new ArrayList<>());
    }

    @org.junit.Test
    public void add() {
        library.add(library.getBooks(), libro);
        boolean libroAnadido = library.getBooks().contains(libro);
        Assert.assertTrue(libroAnadido);
    }

    @org.junit.Test
    public void get() {
        library.add(library.getBooks(), libro);
        Book libroEncontrado = library.get(library.getBooks(), libro);
        Assert.assertEquals(libro, libroEncontrado);
    }

    @org.junit.Test
    public void remove() {
        library.add(library.getBooks(), libro);
        library.remove(library.getBooks(), libro);
        boolean libroEliminado = library.getBooks().contains(libro);
        Assert.assertFalse(libroEliminado);
    }


    @org.junit.Test
    public void update() {
        library.add(library.getBooks(), libro);
        Book libroNuevo = new Book("1984", "George Orwell", 1949, "978-0-45-228285-3");
        library.update(library.getBooks(), libro, libroNuevo);
        boolean resultado = library.getBooks().contains(libroNuevo);
        Assert.assertTrue(resultado);
    }


    @org.junit.Test
    public void buscarLibrosPorAutor() {
        library.add(library.getBooks(), libro);
        List<Book> librosEncontrados = library.buscarLibrosPorAutor("J.K.");        boolean resultado = !librosEncontrados.isEmpty();
        Assert.assertTrue(resultado);
    }

    @org.junit.Test
    public void buscarLibrosPorAnio() {
        library.add(library.getBooks(), libro);
        List<Book> librosEncontrados = library.buscarLibrosPorAnio(1997);
        boolean resultado = !librosEncontrados.isEmpty();
        Assert.assertTrue(resultado);
    }

    @org.junit.Test
    public void buscarUsuarioPorEmail() {
        library.add(library.getUsers(), usuario);
        User usuarioEncontrado = library.buscarUsuarioPorEmail("angel@email.com");
        Assert.assertEquals(usuario, usuarioEncontrado);
    }

    @org.junit.Test
    public void buscarAutorPorNombre() {
        library.add(library.getAuthors(), autor);
        Author autorEncontrado = library.buscarAutorPorNombre("J.K.");
        Assert.assertEquals(autor, autorEncontrado);
    }

    @org.junit.Test
    public void buscarLibroPorTitulo() {
        library.add(library.getBooks(), libro);
        Book libroEncontrado = library.buscarLibroPorTitulo("Harry Potter");
        Assert.assertEquals(libro, libroEncontrado);
    }

    @org.junit.Test
    public void filtrarLibrosPrestadosDeUsuario() {
        usuario.getLibrosPrestados().add(libro);
        List<Book> librosPrestados = library.filtrarLibrosPrestadosDeUsuario(usuario);
        boolean tieneElLibro = librosPrestados.contains(libro);
        Assert.assertTrue(tieneElLibro);
    }
}