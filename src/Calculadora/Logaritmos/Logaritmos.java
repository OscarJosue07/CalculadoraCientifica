package Calculadora.Logaritmos;

import Calculadora.Logaritmos.Constructores.*;

import java.util.Scanner;

public class Logaritmos {
    public void SubMenu(){
        boolean continuar=true;



        Scanner sc =new Scanner(System.in);

        do {
            System.out.println("Logaritmos");
            System.out.println("1) Logaritmo natural");
            System.out.println("2) Logaritmo Base 10");
            System.out.println("3) Logaritmo personalizado");
            System.out.println("4) Regresar al Menu");
            System.out.println("Ingrese Una Opcion: ");
            int opc= sc.nextInt();
            switch (opc){
                case 1:
                    System.out.println("Ingrese Un Numero Para Logaritmo Natural");
                    double v=sc.nextDouble();
                    LogaritmoNatural ln=new LogaritmoNatural(v);
                    ln.resultado();
                    break;
                case 2:
                    System.out.print("Ingrese El Numero Para Logaritmo Base 10: ");
                    double num = sc.nextDouble();
                    LogaritmoBase10 lb10 = new LogaritmoBase10(num);
                    lb10.mostrarResultado();
                    break;
                case 3:
                    System.out.println("Ingrese El Numero: ");
                    double n=sc.nextDouble();
                    System.out.println("Ingrese La Base: ");
                    double b=sc.nextDouble();
                    LogaritmoPersonalizado lp=new LogaritmoPersonalizado(n,b);
                    lp.resultado();
                    break;
                case 4:
                    continuar=false;
                    break;
                default:
                    System.out.println("Opcion No Valida");
                    break;
            }
        }while(continuar);
    }
}