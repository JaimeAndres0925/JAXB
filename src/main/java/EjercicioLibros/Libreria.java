package EjercicioLibros;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "Libreria")
public class Libreria {
    private String nombre;
    private String lugar;
    private List<Libro> libros = new ArrayList();

    public Libreria() {

    }
    public Libreria(String nombre, String lugar) {
        this.nombre = nombre;
        this.lugar = lugar;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getLugar() {
        return lugar;
    }
    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
    @XmlElementWrapper(name = "Libros")
    @XmlElement(name = "Libro")

    public List<Libro> getLibros() {
        return libros;
    }
    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }
    public void addLibro(Libro libro) {
        this.libros.add(libro);
    }

    @Override
    public String toString() {
         return nombre + " " + lugar;
    }

    public void mostrarTitulos() {
        System.out.println("Títulos disponibles:");
        for (Libro l : libros) {
            System.out.println("- " + l.getTitulo());
        }
    }
}

