package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase Perro: Esta clase hereda de la clase Mamifero. Contiene los metodos: dormir, ladrar, grunir(gruñir) y relacionar.
 * Además de un constructor por parámetros "public Perro(String nombre)".
 * @author jmarcos_GO;
 * @version 1.1;
 */

public class Perro extends Mamifero {

    /**
     * Constructor por parámetros "public Perro(String nombre)". El parámetro nombre es heredado de la clase Animal.
     *@param nombre {String} sirve para establecer un nombre al perro.
     */

    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Metodo dormir: devuelve un print: "El perro debe dormir en funcion del ejericio que realiza".
     */

    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Metodo ladrar: devuelve un print: "Es una labor social de guarda".
     */

    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Metodo grunir(gruñir): devuelve un print: "Es un sonido ronco y sostenido".
     */

    void grunir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Metodo relacionar: devuelve un print y el parámetro "p" que referencia a getNombre: "Con el perro:"+ p.getNombre;
     * @param p
     */

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.ToString());
    }
}