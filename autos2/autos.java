public package autos2;

class autos extends vehiculos {

    public autos (String marca, String modelo, double velocidad, double combustible){
        super (marca,modelo,velocidad,combustible);
    }

    @Override
    public double calcularConsumo (double distancia){
        double totalConsumo = distancia/getCombustible();
        return totalConsumo;

    }
}