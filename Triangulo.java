public class Triangulo extends FiguraGeometrica {

private double base;
private double altura;


public Triangulo() {
}

public Triangulo (double base, double altura){

}

@Override
public double calcularArea(){
    return (this.altura * this.base)/2;
}


}


