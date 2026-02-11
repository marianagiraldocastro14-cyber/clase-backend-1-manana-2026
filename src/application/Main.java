package application;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static final int CURRENT_YEAR = 2026;

    public static void main(String[] args) {
        //Definicion de constantes para saludo y año actual.
        final String GREETING_MESSAGE = "¡Hola, bienvenido/a";

        //crear un arreglo que almacenes los nombres de los 5 estudiantes.
        String[] studentNames = {"Ana", "Luis", "María", "Carlos", "Sofía"};

        //crear un arreglo que almacenes los años de nacimiento de los 5 estudiantes.
        int[] birthYears = {2000, 1998, 2001, 1999, 2002};

        //lista de edades como lista no como arreglo.
        List<Integer> ageslist = new ArrayList<>();

        //saludar bienvenido/a.
        showMessage(GREETING_MESSAGE);
        showMessage("-----------------------------------");

        //llenar la lista de edades a partir de los años de nacimiento.
        ageslist = fillAgesList(birthYears);

        //Mostrar los nombres de los estudiantes junto con sus edades.
        for (int i = 0; i < studentNames.length; i++) {
            showMessage(studentNames[i] + " tiene " + ageslist.get(i) + " años.");
        }

    }

    //crear metodo para mensajes.
    public static void showMessage(String message) {
        System.out.println(message);
    }

    //crear metodo para calcular la edad.
    public static int calculateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    //crear metodo para llenar la lista de edades a partir del arreglo de años de nacimiento.
    public static List<Integer> fillAgesList(int[] birthYears) {
        List<Integer> ages = new ArrayList<>();
        for (int birthYear : birthYears) {
            ages.add(calculateAge(birthYear));
        }
        return ages;
    }
}