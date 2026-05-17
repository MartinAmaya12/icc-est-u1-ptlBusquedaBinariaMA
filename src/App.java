import models.Persona;
import controllers.busquedaBinaria;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        busquedaBinaria busquedaBinaria = new busquedaBinaria();

        System.out.println("Ingrese cantidad de Personas de listado: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        Persona[] personas = new Persona[cantidad];

        for(int i = 0; i < personas.length; i++){
            System.out.println(" Ingrese las Personas: ");
            System.out.println(" Nombre: ");
            String nombre = scanner.nextLine();
            
            int edad;
            while(true){
                System.out.println("Edad: ");
                edad = scanner.nextInt();
                scanner.nextLine();

                if(edad >= 0){
                    break;
                }
                System.out.println("La edad ingresada es incorrecta: ");
            }
            personas[i] = new Persona(nombre, edad); 

        }

        System.out.print("\nValor la persona de la edad: ");
        int edadBuscada = scanner.nextInt();
        System.out.println();

        Persona personaEncontrada = busquedaBinaria.findPersonaByEdad(personas, edadBuscada);

        if (personaEncontrada != null) {
            System.out.println("La persona con la edad " + personaEncontrada.getEdad() + " es " + personaEncontrada.getNombre());
        } else {
            System.out.println("Elemento no encontrado.");
        }
    }
}
