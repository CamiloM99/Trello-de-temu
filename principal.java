public class principal {
    public static void main(String[] args) {
        
        Calculadora calculadora1 = new Calculadora();

        calculadora1.valor1 = 10;
        calculadora1.valor2 = 2;

        System.out.println("la suma es: "+calculadora1.suma());
        System.out.println("la resta es: "+calculadora1.resta());
        System.out.println("la multiplicacion es: "+calculadora1.multiplicacion());

        if (calculadora1.valor2 == 0) {
            System.out.println("el dvisor debe ser mayor a 0");
            
        }else{
            System.out.println("la division es: "+calculadora1.division());
        }
    }
}
