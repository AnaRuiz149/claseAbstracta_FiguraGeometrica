public class App {
    public static void main(String[] args) throws Exception {
 

        // Instanciar objetos
Cuadrado cuadrado1 = new Cuadrado(4.0);
Circulo circulo1 = new Circulo(2.5);
Triangulo trinagulo1 = new Triangulo(4, 10);


System.out.println(circulo1.calcularArea());
System.out.println(cuadrado1.calcularArea());
        System.out.println(trinagulo1.calcularArea());
    }
}
