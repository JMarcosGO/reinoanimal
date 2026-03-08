package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase Gato: Esta clase hereda de la clase Mamifero. Contiene los metodos dormir, maullar, relacionar, getPelos y setPelos;
 * estos ultimos acceden y modifican el valor de pelos.
 * Tiene además un constructor por parámetros "public Gato(String nombre)".
 * @author jmarcos_GO;
 * @version 1.1;
 */

public class Gato extends Mamifero {

    private int pelos;

    /**
     * Constructor con un parámetro (String nombre) el cual hereda de la clase Animal.
     * @param nombre {String} sirve para ponerle un nombre al gato.
     */

    public Gato(String nombre) {
        super(nombre);
    }

    /**
     * Metodo dormir: devuel un print: "El gato se pasa todo el dia durmiendo".
     */

    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Metodo maullar: devuel un print: "Es lo que hacen los gatos".
     */

    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Metodo relacionar: devuelve un print y el parámetro "p" que referencia a getNombre: "Con el gato:"+ p.getNombre;
     * @param p {Animal} Relaciona un animal con el gato del constructor Gato.
     */

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.ToString());
    }

    /**
     * Metodo getPelos: devuelve el valor de pelos "return pelos".
     * @return {int} devuelve el valor de la variable "pelos"
     */

    public int getPelos() {
        return pelos;
    }

    /**
     * Metodo setPelos: establece el valor del parámetro en la variable pelos.
     * @param pelos {int} sirve para establecer un valor a la variable pelos.
     */

    public void setPelos(int pelos) {
        this.pelos = pelos;
    }
}