package Calculadora.FuncionesTrigonometricas.Constructores;

public class Cosecante {
    double grados;
    public Cosecante(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double sen=Math.sin(radianes);

        if(Math.abs(sen)<1e-10){
            System.out.println("La Cosecante Es Indefinida Para Este Angulo");
            }else{
            System.out.println("Resultado:"+(1/sen));
        }

    }
}
