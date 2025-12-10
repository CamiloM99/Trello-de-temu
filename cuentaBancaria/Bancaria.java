package cuentaBancaria;

public class Bancaria {
    private int numeroCuenta;
    private String titular;
    private double saldo;

    public Bancaria (int numeroCuenta, String titular, double saldo){

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo =saldo;
    }
    
    public int getnumeroCuenta(){
        return numeroCuenta;
    }

    public void setnumeroCuenta(int numeroCuenta){
        this.numeroCuenta = numeroCuenta;
    }

    public String gettitular(){
        return titular;
    }

    public void settitular(String titular){
        this.titular = titular;
    }

    public double getsaldo(){
        return saldo;
    }
    public void setsaldo(double saldo){
        if (saldo >=0) {
            this.saldo = saldo;
        }else{
            System.out.println("saldo insuficiente");
        }
    }
    public void informacionBancario(){
        System.out.println("su numero de cuenta es: "+numeroCuenta);
        System.out.println("el titular es: "+titular);
        System.out.println("su saldo es de: "+saldo);
    }

    public void depositar(double monto){
        saldo += monto;
    }
    public void retiro(double monto){
        saldo -= monto;

    }
}

