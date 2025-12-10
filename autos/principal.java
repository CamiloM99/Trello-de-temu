package autos;

import java.util.Scanner;

public class principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        Coche coche1 = new Coche();
        

        System.out.println("ingrese la marca del carro");
        coche1.marca = scanner.nextLine();

        System.out.println("ingrese el modelo del carro");
        coche1.modelo = scanner.nextLine();

        coche1.velocidad = 0;

        int opcion =0;

        do {
            System.out.println("selecione la opcion que desea");
            
            System.out.println("opcion 1."+"\n"+"desea acelerar");
            System.out.println("opcion 2."+"\n"+"desea frenar");
            System.out.println("opcion 3."+"\n"+"desea ver la velocidad actual");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    int vA = coche1.acelerar();
                     System.out.println("Su vehiculo a acelerado su velocidad actual es: " + vA); 
                    break;
                case 2:
                    int vF = coche1.frenar();
                    System.out.println("su vehiculo a frenado un poco su velocidad actual es de: "+ vF); 
                    break;

                case 3:
                    System.out.println("su vehiculo se a detenido"); 
                    break;
                default:
                    System.out.println("la opcion que seleciono es incorrecta selecione una opcion del 1 al 3");
                    break;
            }
            
        } while (opcion != 3);
        scanner.close();
    }
    
}

