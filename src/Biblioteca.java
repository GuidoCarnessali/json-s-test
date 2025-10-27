import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nombreBiblioteca;
    private List<Libro> libros = new ArrayList<Libro>();

    public Biblioteca(String nombreBiblioteca) {
        this.nombreBiblioteca = nombreBiblioteca;
        this.libros = libros;
    }

    public Biblioteca() {
    }

    public String getNombreBiblioteca() {
        return nombreBiblioteca;
    }

    public void setNombreBiblioteca(String nombreBiblioteca) {
        this.nombreBiblioteca = nombreBiblioteca;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void addLibro (Libro l)
    {
        libros.add(l);
    }

    public void removeLibro (Libro l)
    {
        libros.remove(l);
    }
}
