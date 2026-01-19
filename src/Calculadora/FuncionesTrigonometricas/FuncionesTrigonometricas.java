package Calculadora.FuncionesTrigonometricas;

import Calculadora.FuncionesTrigonometricas.Constructores.*;

import java.util.Scanner;

public class FuncionesTrigonometricas {
    public void SubMenu(){
        boolean continuar=true;

        Scanner sc =new Scanner(System.in);

        do {
            System.out.println("Funciones Trigonometricas");
            System.out.println("1) Seno");
            System.out.println("2) Coseno");
            System.out.println("3) Tangente");
            System.out.println("4) Secante");
            System.out.println("5) Cosecante");
            System.out.println("6) Cotangente");

            System.out.println("4) Regresar Al Menu");
            System.out.println("Ingrese Una Opcion: ");
            int opc= sc.nextInt();
            switch (opc){
                case 1:
                    System.out.println("Ingrese El Angulo En Grados: ");
                    double angSen=sc.nextDouble();
                    Seno s=new Seno(angSen);
                    s.resultado();
                    break;
                case 2:
                    System.out.println("Ingrese El Angulo En Grados: ");
                    double angCos=sc.nextDouble();
                    Coseno c=new Coseno(angCos);
                    c.resultado();
                    break;
                case 3:
                    System.out.println("Ingrese El Angulo En Grados: ");
                    double angTan=sc.nextDouble();
                    Tangente t=new Tangente(angTan);
                    t.resultado();
                    break;
                case 4:
                    System.out.println("Ingrese El Angulo En Grados: ");
                    double angSec=sc.nextDouble();
                    Secante S=new Secante(angSec);
                    S.resultado();
                    break;
                case 5:
                    System.out.println("Ingrese El Angulo En Grados: ");
                    double angCsc=sc.nextDouble();
                    Cosecante C=new Cosecante(angCsc);
                    C.resultado();
                    break;
                case 6:
                    System.out.println("Ingrese El Angulo En Grados: ");
                    double angCot=sc.nextDouble();
                    Cotangente Ct=new Cotangente(angCot);
                    Ct.resultado();
                    break;
                case 7:
                    continuar=false;
                    break;
                default:
                    System.out.println("Opcion No Valida");
                    break;
            }
        }while(continuar);
    }
}