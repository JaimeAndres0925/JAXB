package EjercicioLibros;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;
import java.util.Scanner;

public class Main {
    private static final String FILE_PATH = "libreria.xml";
    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) throws JAXBException {

        JAXBContext contexto = JAXBContext.newInstance(Libreria.class);
        File file = new File(FILE_PATH);

        Libreria libreria;

        if (!file.exists()) {
            libreria = new Libreria("Las hojas", "Getafe");
            libreria.addLibro(new Libro("Cervantes", "El Quijote", "Barco de vapor", "1234", "50.0"));
            libreria.addLibro(new Libro("Fernando de Rojas", "La Celestina", "Anaya", "5678", "49.0"));
            guardarXML(contexto, libreria);

        } else {
            Unmarshaller um = contexto.createUnmarshaller();
            libreria = (Libreria) um.unmarshal(file);
        }

        while (true) {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Añadir libro");
            System.out.println("2. Mostrar libros por autor");
            System.out.println("3. Mostrar títulos desde XML");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            int opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1 -> anadirLibro(libreria,contexto);
                case 2 -> mostrarlibros(libreria);
                case 3 -> mostrarTitulos(contexto);

                case 4-> {
                    return;
                }


                default-> System.out.println("Opción no válida.");
            }
        }
    }
    public static void anadirLibro(Libreria libreria, JAXBContext contexto) throws JAXBException {
        System.out.print("Autor: ");
        String autor = teclado.nextLine();
        System.out.print("Título: ");
        String titulo = teclado.nextLine();
        System.out.print("Editorial: ");
        String editorial = teclado.nextLine();
        System.out.print("ISBN: ");
        String isbn = teclado.nextLine();
        System.out.print("Precio: ");
        String precio = teclado.nextLine();

        Libro nuevo = new Libro(autor, titulo, editorial, isbn, precio);
        libreria.addLibro(nuevo);
        guardarXML(contexto, libreria);
        System.out.println("Libro agregado y guardado en XML.");

    }

    public static void mostrarlibros(Libreria libreria) {
        System.out.print("Ingrese el autor: ");
        String nombreAutor = teclado.nextLine();
        System.out.println("Libros de " + nombreAutor + ":");
        for (Libro libro : libreria.getLibros()) {
            if (libro.getAutor().equals(nombreAutor)) {
                System.out.println(libro);
            }
        }

    }
    public static void mostrarTitulos(JAXBContext contexto) throws JAXBException {
        Unmarshaller um = contexto.createUnmarshaller();
        Libreria libreriaLeida = (Libreria) um.unmarshal(new File(FILE_PATH));
        libreriaLeida.mostrarTitulos();
    }
    private static void guardarXML(JAXBContext contexto, Libreria libreria) throws JAXBException {
        Marshaller m = contexto.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        m.marshal(libreria, new File(FILE_PATH));
    }
}
