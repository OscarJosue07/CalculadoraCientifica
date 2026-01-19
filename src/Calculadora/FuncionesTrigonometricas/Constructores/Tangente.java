package Calculadora.FuncionesTrigonometricas.Constructores;

public class Tangente {
    double grados;
    public Tangente(double g){
        this.grados=g;
    }
    public void resultado(){
        if (Math.abs(grados%180)==90){
            System.out.println("La Tangente De "+grados+"° es Indefinida");
            } else{
            double radianes=Math.toRadians(grados);
            double resultado=Math.tan(radianes);
            System.out.println("Resultado:"+resultado);
        }


    }
}
