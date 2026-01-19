package Calculadora;

import Calculadora.OperacionesBasicas.OperacionesBasicas;
import Calculadora.Logaritmos.Logaritmos;
import Calculadora.FuncionesTrigonometricas.FuncionesTrigonometricas;

import java.util.Scanner;

public class Calculadora {


    public void menu(){

        OperacionesBasicas ope =new OperacionesBasicas();
        Logaritmos log=new Logaritmos();
        FuncionesTrigonometricas ft=new FuncionesTrigonometricas();

        Scanner sc = new Scanner(System.in);

        boolean continuar = true;
        do {

            System.out.println("Calculadora Cientifica");
            System.out.println("1) Operaciones basicas");
            System.out.println("2) Logaritmos");
            System.out.println("3) Operaciones de trigonometria");
            System.out.println("4) Salir De La Calculadora");
            System.out.println("Ingrese El Tipo De Operacion Que Desea Realizar: ");

            int opc = sc.nextInt();



            switch (opc) {
                case 1:
                    ope.SubMenu();
                    break;
                case 2:
                    log.SubMenu();
                    break;
                case 3:
                    ft.SubMenu();
                    break;
                case 4:
                    System.out.println("Saliendo De La Calculadora...");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opcion Invalida");
            }
        } while(continuar);
    }
}
