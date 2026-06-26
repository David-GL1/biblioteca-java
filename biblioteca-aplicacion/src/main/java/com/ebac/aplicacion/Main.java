package com.ebac.aplicacion;

import com.ebac.biblioteca.Author;
import com.ebac.biblioteca.Book;
import com.ebac.biblioteca.User;
import com.ebac.negocio.Library;
import com.ebac.negocio.exepciones.AutorNoEncontradoException;
import com.ebac.negocio.exepciones.LibroNoDisponibleException;
import com.ebac.negocio.exepciones.UsuarioNoRegistradoException;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book libro1 = new Book("Cien años de soledad", "Gabriel García Márquez", 1967, "978-0-06-088328-7");
        Book libro2 = new Book("El principito", "Antoine de Saint-Exupéry", 1943, "978-0-15-601219-5");
        Book libro3 = new Book("1984", "George Orwell", 1949, "978-0-45-228285-3");
        Book libro4 = new Book("Don Quijote", "Miguel de Cervantes", 1605, "978-0-14-243723-0");
        Book libro5 = new Book("Harry Potter", "J.K. Rowling", 1997, "978-0-74-753269-9");

        Author autor1 = new Author("Gabriel", "García Márquez", "Escritor colombiano", new ArrayList<>());
        Author autor2 = new Author("George", "Orwell", "Escritor británico", new ArrayList<>());
        Author autor3 = new Author("J.K.", "Rowling", "Escritora británica", new ArrayList<>());

        User usuario1 = new User("Angel", "angel@email.com", "password123", new ArrayList<>());
        User usuario2 = new User("Maria", "maria@email.com", "password456", new ArrayList<>());

        List<Book> libros = List.of(libro1, libro2, libro3, libro4, libro5);
        libros.forEach(libro -> library.add(library.getBooks(), libro));

        List<Author> autores = List.of(autor1, autor2, autor3);
        autores.forEach(autor -> library.add(library.getAuthors(), autor));

        List<User> usuarios = List.of(usuario1, usuario2);
        usuarios.forEach(usuario -> library.add(library.getUsers(), usuario));


        System.out.println("=== Libros por autor: Miguel de Cervantes ===");
        List<Book> librosPorAutor = library.buscarLibrosPorAutor("Miguel de Cervantes");
        System.out.println(librosPorAutor);

        System.out.println("=== Libros publicados en 1949 ===");
        List<Book> librosPorAnio = library.buscarLibrosPorAnio(1949);
        System.out.println(librosPorAnio);

        System.out.println("=== Buscar usuario por email ===");
        try {
            User usuarioEncontradoEmail = library.buscarUsuarioPorEmail("maria@email.com");
            System.out.println(usuarioEncontradoEmail);
        } catch (UsuarioNoRegistradoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("=== Buscar autor por nombre ===");
        try {
            Author autorEncontradoNombre = library.buscarAutorPorNombre("George");
            System.out.println(autorEncontradoNombre);
        } catch (AutorNoEncontradoException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("=== Buscar libro por título ===");
        try {
            Book libroNodisponible = library.buscarLibroPorTitulo("Cien años de soledad");
            System.out.println(libroNodisponible);
        } catch (LibroNoDisponibleException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("=== Libros prestados de Angel ===");
        usuario1.getLibrosPrestados().add(libro1);
        List<Book> librosPrestados = library.filtrarLibrosPrestadosDeUsuario(usuario1);
        System.out.println(librosPrestados);
    }
}
