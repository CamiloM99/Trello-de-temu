package autos;

public class Coche {

    String marca;
    String modelo;
    int velocidad;

    public int velocidadActual() {
        return velocidad;
    }

    public int acelerar() {
        return velocidad += 10;
    }

    public int frenar() {
        return velocidad -= 10;
    }

}
