package cuentaBancaria;

public class principal {
    public static void main(String[] args) {
        Bancaria bancaria1 = new Bancaria(8992964, "Camilo", 2000);

        System.out.println("------ informacion Bancaria inicial-------");
        bancaria1.informacionBancario();

        System.out.println();

        System.out.println("---- ingreso de saldo----");
        bancaria1.depositar(2000);

        System.out.println("------ informacion Bancaria actualizada-------");
        bancaria1.informacionBancario();

        System.out.println("-- retiro de saldo en cajero----");
        bancaria1.retiro(1000);

        System.out.println("------ informacion Bancaria actualizada-------");
        bancaria1.informacionBancario();
    }
    
}
