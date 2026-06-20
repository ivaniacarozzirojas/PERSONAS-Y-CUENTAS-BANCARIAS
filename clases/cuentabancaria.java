package clases;

import java.util.ArrayList;
import java.util.Random;

public class cuentabancaria {

    // Atributos
    private double saldo;
    private persona titular;
    private int numeroCuenta;

    // Lista estática
    private static ArrayList<cuentabancaria> listaDeCuentasBancarias = new ArrayList<>();

    // Constructor
    public cuentabancaria(double saldo, persona titular) {
        this.saldo = saldo;
        this.titular = titular;

        Random random = new Random();
        this.numeroCuenta = 100000 + random.nextInt(900000);

        listaDeCuentasBancarias.add(this);
    }

    // Getters
    public double getSaldo() {
        return saldo;
    }

    public persona getTitular() {
        return titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    // Setters
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTitular(persona titular) {
        this.titular = titular;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    // Depositar
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito realizado.");
        }
    }

    // Retirar
    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro realizado.");
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }

    // Mostrar información
    public void despliegaInformacion() {

        System.out.println("------------");
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);

        System.out.println("Titular:");
        titular.despliegaInformacion();
    }

    // Método estático
    public static void imprimeInformacionDeTodasLasCuentas() {

        System.out.println("\nTODAS LAS CUENTAS\n");

        for (cuentabancaria cuenta : listaDeCuentasBancarias) {
            cuenta.despliegaInformacion();
        }
    }
}