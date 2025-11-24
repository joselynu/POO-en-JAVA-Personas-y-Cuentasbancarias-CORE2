import clases.Persona;
import clases.Cuentabancaria;
public class Aplicacion {
    public static void main(String[] args) {
        //instancias de la clase de persona
        Persona persona1 = new Persona("Elisabeth", 30);
        Persona persona2 = new Persona ("Jefferson", 40);
        Persona persona3 = new Persona ("Key", 37);

        //Intancias de la clase de cuenta bancaria

        Cuentabancaria cuenta1 = new Cuentabancaria(1000.00, persona1);
        Cuentabancaria cuenta2 = new Cuentabancaria(2000.00, persona2);
        Cuentabancaria cuenta3 = new Cuentabancaria(1500.00, persona3);

//realizar algunas operaciones  de depósito, y retiro en las secuencias bancarias
//operaciones y saldos de cuenta
        cuenta1.depositar(500.00);
        System.out.println(cuenta1.getSaldo());
        cuenta1.retirar(100.00);
        System.out.println(cuenta1.getSaldo());
        System.out.println("-----------------------------");

        cuenta2.depositar(250.00);
        System.out.println(cuenta2.getSaldo());
        cuenta2.retirar(300.00);
        System.out.println(cuenta2.getSaldo());
        System.out.println("----------------------------");

        cuenta3.depositar(1000.00);
        System.out.println(cuenta3.getSaldo());
        cuenta3.retirar(5000.00);
        System.out.println(cuenta3.getSaldo());
        System.out.println("-----------------------------");
        //Aquí imprimimos la info de todas las cuentas bancarias
        Cuentabancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
