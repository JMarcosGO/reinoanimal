package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase Mamifero: esta clase contiene los metodos reproducir y relacionar, heredados de la clase animal.
 * También tiene un constructor por parámetros "public Mamifero (String nombre)".
 * @author jmarcos_GO;
 * @version 1.1;
 */
public class Mamifero extends Animal {

    /**
     * Constructor por parámetros: devuelve un parámetro "(String nombre)" heredado de la superclase: "super(nombre)";
     * @param nombre {String}
     */

    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Metodo reproducir: devuelve un print: "La reproduccion es vivipara";
     */

    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Metodo relacionar: devuelve un print y el parámetro "m" que referencia a getNombre: "Con el mamifero:"+ p.getNombre;
     * @param m {Animal}
     */

    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.ToString());
    }
}