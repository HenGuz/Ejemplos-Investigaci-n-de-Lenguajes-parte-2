import java.util.*;
public class Prueba {

    public static void main(String[] args) {

        // Lista
        List<String> lista = new ArrayList<>(
                Arrays.asList("tigre", "leon", "jirafa", "elefante", "murcielago")
        );

        List<String> lista2 = new ArrayList<>(lista);
        lista2.addAll(Arrays.asList("gato", "perro", "capibara"));

        // Tupla
        Mascota mascota = new Mascota("Perro", 8);

        String animal = mascota.getNombre();
        int edad = mascota.getEdad();

        // Mapa
        Map<String, Integer> estudiantes = new HashMap<>();
        estudiantes.put("Luis", 19);
        estudiantes.put("María", 18);
        estudiantes.put("Angél", 20);

        // Imprimir estructuras de datos
        System.out.println(lista2.isEmpty());     // null lista2
        System.out.println(lista.get(0));         // head lista
        System.out.println(lista.subList(1, lista.size())); // tail lista
        System.out.println(lista.size());         // length lista
        System.out.println(mascota);
        System.out.println(animal);
        System.out.println(edad);
    }
}

// Clase para tupla
class Mascota {
    private String nombre;
    private int edad;

    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "(" + nombre + ", " + edad + ")";
    }
}