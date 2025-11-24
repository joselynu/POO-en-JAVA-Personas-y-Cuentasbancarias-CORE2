package clases;
import java.util.ArrayList;
import java.util.Random;

public class Cuentabancaria {
    private double saldo;
    private int numeroCuenta;
    private Persona titular;

    //un atributo estáti con tipo lista
    private static ArrayList<Cuentabancaria>  listaDeCuentasBancarias = new ArrayList<>();

    public Cuentabancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = generarNumeroCuenta();
        listaDeCuentasBancarias.add(this);
    }

    //gettesr y setters

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular(){
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta(){
        return numeroCuenta;

    }
//Generar número de cuenta de 6 dígitos*** como se genera aleatoriamente se usa random
    private  int generarNumeroCuenta(){
        Random random = new Random();
        int numeroCuenta =  100000 + random.nextInt(900000);
        return numeroCuenta;
    }

//Métodos de depósito, retiro y desplegar información
    public void depositar(double monto){
        if(monto > 0){
            saldo += monto;
            System.out.println("Deposito realizado de forma éxitosa, por el monto de $:"+ monto );

        }else {
            System.out.println("Monto no válido para depositar");
        }
    }

    public void  retirar(double monto){
        if(monto > 0 && monto <= saldo){
            saldo-= monto;
            System.out.println("Retiro de dinero realizado de forma éxitosa, por el monto de $:" + monto);
        }else if (monto > saldo){
            System.out.println("Fondos insuficientes");
        }else {
            System.out.println("Monto no válido para el retiro");

        }
    }

    public void despliegaInformacion(){
        System.out.println("Número de Cuenta:" + numeroCuenta);
        System.out.println("Títular de la cuenta: " + titular.getNombre() + "edad" + titular.getEdad() );
        System.out.println("Saldo de la cuenta: "  +  saldo);
    }

    //Método para mostrar la información de todas las cuentas bancarias

    public static void imprimeInformacionDeTodasLasCuentas(){
        for(Cuentabancaria cuenta: listaDeCuentasBancarias){
            cuenta.despliegaInformacion();
        }
        System.out.println("////////////////////////");
        
    }
}

