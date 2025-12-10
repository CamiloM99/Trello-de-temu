package autos2;

public class vehiculos {
    private String marca;
    private String modelo;
    private double velocidad;
    private double combustible;

    public vehiculos (String marca, String modelo, double velocidad, double combustible){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = velocidad;
        this.combustible = combustible;

    }

    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(double combustible) {
        this.combustible = combustible;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }
    
    public double calcularConsumo (double distancia){
        System.out.println("el combustible gastado"+ (distancia/combustible));
        return calcularConsumo(distancia);
        
    }
    
}
