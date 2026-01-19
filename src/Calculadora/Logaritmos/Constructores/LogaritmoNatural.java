package Calculadora.Logaritmos.Constructores;

public class LogaritmoNatural {
    double valor;
    public LogaritmoNatural(double v){
        this.valor=v;
    }
    public void resultado(){
        if(valor<=0){
            System.out.println("El Numero Debe Ser Mayor a 0 Para Calcular ln");

        }else{
            System.out.println("Resultado: "+Math.log(valor));
        }
    }
}
