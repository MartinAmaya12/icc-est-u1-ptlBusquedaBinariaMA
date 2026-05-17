package controllers;

import models.Persona;

public class busquedaBinaria {
    public Persona findPersonaByEdad(Persona[] personas, int edad){
        sortPersonaByedad(personas);
        int bajo = 0;
        int alto = personas.length - 1;

        while(bajo <= alto){
            int centro = (bajo + alto) / 2;
            int valorCentro = personas[centro].getEdad();

            for(int i = bajo; i <= alto; i++){
                System.out.print(personas[i].getEdad());
                if(i < alto){
                    System.out.print(" | ");
                }
            }
            System.out.println();

            System.out.print("Bajo= " + bajo  + " alto= " + alto + " centro= " + centro + " valor centro= " + valorCentro);

            if(personas[centro].getEdad() == edad){
                System.out.println( "  --> ENCONTRADO\n");
                return personas[centro];
            }

            if(personas[centro].getEdad() > edad){
                System.out.println("  --> IZQUIERDA\n");
                alto = centro - 1;
            }else{
                System.out.println("  --> DERECHA\n");
                bajo = centro + 1;
            }
        }
        return null;
    }


    private void sortPersonaByedad(Persona[] personas){
        for (int i = 0; i < personas.length; i++) {
            
            boolean cambio = true; 
            for (int j = 0; j < personas.length - 1 - i; j++) {
                if (personas[j].getEdad() > personas[j + 1].getEdad()) {
                    Persona aux = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = aux;
                }
            }
            // Tu validación de corte de ciclo de clase
            if (!cambio) {
                break;
            }
        }
    }
}

