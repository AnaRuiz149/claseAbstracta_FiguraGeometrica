public class Cuadrado extends FiguraGeometrica {
private double lado;

public Cuadrado (){

}

public Cuadrado(double lado){
    this.lado = lado;
}

@Override
public double calcularArea(){
return this.lado * this.lado;
}
}


