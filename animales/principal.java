package animales;

public class principal {
    public static void main(String[] args) {
        
        Coche miCoche = new Coche("toyota","Corolla","rojo", 0);
        System.out.println("-------DETALLES INICIALES----------");
        miCoche.mostrarDetalle();

        System.out.println("\n-----CAMBIO DE COLOR-----");
        miCoche.cambiarColor("Negro");

        System.out.println("\n-----DETALLES ACTUALIZADOS----");
        miCoche.mostrarDetalle();

        System.out.println("\n----ARRANCANDO EL COCHE----");
        miCoche.arrancar();

        System.out.println("\n----NUEVA VELOCIDAD----");
        miCoche.velocidadActual(50);

        System.out.println("\n-----DETALLES ACTUALIZADOS----");
        miCoche.mostrarDetalle();

    }
    
}
