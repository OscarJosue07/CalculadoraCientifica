package Calculadora.FuncionesTrigonometricas.Constructores;

public class Cotangente {
    double grados;
    public Cotangente(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double tan=Math.tan(radianes);

        if(Math.abs(tan)<1e-10){
            System.out.println("La Cosecante Es Indefinida Para Este Angulo");
        }else{
            System.out.println("Resultado:"+(1/tan));
        }

    }
}
