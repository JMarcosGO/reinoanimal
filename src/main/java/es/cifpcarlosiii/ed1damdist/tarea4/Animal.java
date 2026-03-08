package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Descripción de la clase:
 * La clase Animal es la superclase es decir es de la cual hereda la clase hija:
 * Mamífero y de Mamífero heredan la clase Gato y la clase Perro.
 * Contiene los metodos: comer, dormir, relacionar y reproducir.
 * Además tiene un constructor por defecto y otro por parámetros.
 * @author JMarcos
 * @version 1.1
 */

public class Animal {

    private String nombre;

    /**
     * Constructor por defecto: devuelve por defecto un nombre: ajolote.
     */

    public Animal() {
        nombre = "ajolote";
    }

    /**
     * Constructor por parámetros:
     * @param nombre {String} sirve para establecer un nombre al animal.
     */

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Metodo comer: devuelve un print: "Necesita comer diarimente para sobrevivir";
     */

    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /**
     * Metodo dormir: devuelve un print: "Dormir es indispensable para descansar";
     */

    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Metodo reproducir: devuelve un print: "Originar nuevos seres vivos";
     */

    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Metodo relacionar: devuelve un print y el parámetro "a" que referencia a getNombre: "Con el animal:"+ a.getNombre;
     * @param a {Animal} sirve para obtener el nombre del animal.
     */

    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * ToString.
     * @return {String} devuelve el nombre dado por el constructor por parámetros.
     */

    String ToString() {
        return this.getNombre();
    }

    /**
     * Metodo getNombre: devuelve el nombre dado por el constructor por parámetros Animal(String nombre);
     * @return {String} devuelve el valor de nombre.
     */

    public String getNombre() {
        return nombre;
    }

    /**
     * Metodo setNombre: establece el valor dado de la variable this.nombre en la variable nombre del constructor.
     * @param nombre {nombre} establece un nombre al animal
     */

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}