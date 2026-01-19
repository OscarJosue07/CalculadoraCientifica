package Calculadora.FuncionesTrigonometricas.Constructores;

public class Seno {
    double grados;
    public Seno(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double resultado=Math.sin(radianes);
        System.out.println("Resultado:"+resultado);
    }
}
