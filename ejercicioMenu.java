
import java.util.Scanner;

public class ejercicioMenu {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

       
        String [] arrayPersonas = new String [100];
        String [] arrayMascotas = new String [100];
        int contador = 0; 
        int opcion = scanner.nextInt();

        do {
        System.out.println("                     MENU            ");
        System.out.println("ingrese la opcion que desea ejecutar.");
        System.out.println("Opcion 1."+"\n"+"ingresar usuario y su cantidad de mascotas");
        System.out.println("Opcion 2."+"\n"+"Ver usuario y sus mascotas");
        System.out.println("Opcion 3."+"\n"+"Salir");

        System.out.println("Seleccione una opcion del 1 al 3");

        

        scanner.nextLine();

        switch (opcion) {
            case 1:
                if (contador < arrayPersonas.length) {
                    System.out.println("ingrese el nomre del usuario");
                    arrayPersonas [contador] = scanner.nextLine();

                    System.out.println("ingrese el nombre de la mascota");
                    arrayMascotas [contador] = scanner.nextLine();

                    contador++;

                    System.out.println("se agrego correctamente");
                    
                } else{
                    System.out.println("no se puede ingresar mas personas (base de datos llena)");
                }

                break;

            case 2:
                System.out.println("Lista de personas");
                if (contador== 0) {
                    System.out.println("no hay usuarios agregados");
                    
                }else{
                    for (int i = 0; i < contador; i++) {

                        System.out.println((i + 1) + " ."+arrayPersonas[i] + " tiene "+ arrayMascotas[i] );
                        
                    }
                }

                break;

            case 3:
                System.out.println("Saliendo del programa.");

                break;

            default:
                System.out.println("Opcion invalidad ingrese un numero del 1 al 3");
                    
                }
            
        } while (opcion != 4);

        
      
                
            
        scanner.close();
    
    }
    
}
       
        
        
