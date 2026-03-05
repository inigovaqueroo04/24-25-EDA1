package entregas.vaqueroInigo.ListaBasica;

public class Ejemplo {

    public static void main(String[] args) {
        List listaDeSobrinos = new List();

        mostrarFila(listaDeSobrinos);
        System.out.println("¿Está vacía? " + listaDeSobrinos.isEmpty());

        listaDeSobrinos.insertEnd("Juanito");
        listaDeSobrinos.insertEnd("Pepito");
        listaDeSobrinos.insertEnd("Anita");

        System.out.println("¿Está vacía? " + listaDeSobrinos.isEmpty());

        mostrarFila(listaDeSobrinos);

        listaDeSobrinos.insertEnd("Luisito");

        System.out.println("Tamaño: " + listaDeSobrinos.size());

        listaDeSobrinos.deleteEnd();
        System.out.println("Tamaño: " + listaDeSobrinos.size());

        mostrarFila(listaDeSobrinos);

        Node encontrado = listaDeSobrinos.search("Pepito");
        if (encontrado != null) {
            System.out.println("Se encontró: " + encontrado.getValue());
        } else {
            System.out.println("No se encontró el valor");
        }
    }

    static void mostrarFila(List filaDeSobrinos) {
        String[] sobrinos = filaDeSobrinos.listAll();

        System.out.println("LA FILA" + "-".repeat(18));
        for (String sobrino : sobrinos) {
            System.out.println(sobrino);
        }
        System.out.println("-".repeat(25));
    }
}