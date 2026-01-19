package Calculadora.FuncionesTrigonometricas.Constructores;

public class Secante {
    double grados;
    public Secante(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double cos=Math.cos(radianes);

        if(Math.abs(cos)<1e-10){
            System.out.println("La Secante Es Indefinida Para Este Angulo");
        }else{
            System.out.println("Resultado:"+(1/cos));
        }

    }
}
