package animales;

public class Coche {

    private String marca;
    private String modelo;
    private String color;
    private int kilometraje;

    public Coche(String marca, String modelo, String color, int kilometraje){
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.kilometraje =kilometraje;
    }

    public void mostrarDetalle(){
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Color: "+color);
        System.out.println("su velocidad es: "+kilometraje);
    }
    public void cambiarColor(String nuevoColor){
        System.out.println("Cambiando el color de "+color+" a "+nuevoColor);
        this.color =nuevoColor;
    }
    public void arrancar(){
        System.out.println("El coche "+marca+ " "+modelo+" ha arrancado");

    }

    public void velocidadActual(int nuevaVelocidad){
        System.out.println("su velocidad a cambiado de "+kilometraje+" a "+nuevaVelocidad);
        this.kilometraje =nuevaVelocidad;   

    }


}
