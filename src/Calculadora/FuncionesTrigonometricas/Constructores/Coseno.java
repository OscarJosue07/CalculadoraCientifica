package Calculadora.FuncionesTrigonometricas.Constructores;

public class Coseno {
    double grados;
    public Coseno(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double resultado=Math.cos(radianes);
        System.out.println("Resultado:"+resultado);
    }
}
