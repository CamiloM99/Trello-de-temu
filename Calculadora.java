public class Calculadora{
    
    int valor1;
    int valor2;

    public int suma (){
        int resultado= valor1+valor2;
        return resultado;
    }

    public int resta(){
        int resultado = valor1- valor2;
        return resultado;
    }

    public int multiplicacion(){
        int resultado = valor1 * valor2;
        return resultado;
    }

    public float division (){
        float resultado = valor1 / valor2;
        return resultado;

    }
}