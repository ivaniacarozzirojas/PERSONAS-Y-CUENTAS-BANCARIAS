import clases.persona;
import clases.cuentabancaria;

public class Aplicacion {

    public static void main(String[] args) {

        persona p1 = new persona("Ivania", 25);
        persona p2 = new persona("Pedro", 30);
        persona p3 = new persona("Camila", 22);

        cuentabancaria c1 = new cuentabancaria(50000, p1);
        cuentabancaria c2 = new cuentabancaria(100000, p2);
        cuentabancaria c3 = new cuentabancaria(75000, p3);

        c1.depositar(10000);

        System.out.println(c1.getSaldo());

        cuentabancaria.imprimeInformacionDeTodasLasCuentas();
    }
}