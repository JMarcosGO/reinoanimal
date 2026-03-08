package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase Principal: Esta clase contiene el metodo Main de este proyecto además de los objetos y demás métodos de clase.
 * @author jmarcos_GO;
 * @version 1.1;
 */

public class Principal {

    /**
     * Metodo Main: instancia un constructor por defecto: animal y los siguientes
     * constructores por parámetros: mamifero, toby e isidoro.
     * Además, tiene un Array de tamaño 4 "Animal array[] = new Animal[4]".
     * Más abajo hay un for el cual sirve para recorrer el array para poder
     * interpretar los if que contiene.
     * @param args argumentos de la clase.
     */

    public static void main(String[] args) {

/*
Esquema de clases de reino-animal        
                  Animal
                    |
                    |
                Mamifero
                /       \
               /         \        
          Perro          Gato
*/

        Animal animal = new Animal();

        Mamifero mamifero = new Mamifero("Perry");

        Perro toby = new Perro("Max");

        Gato isidoro = new Gato("Wilson");

        isidoro.setPelos(4);

        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        Animal array[] = new Animal[4];

        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        for (int i = 0; i < array.length; i++) {
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }
    }
}
