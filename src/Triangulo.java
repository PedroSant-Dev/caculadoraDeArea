public class Triangulo extends Figura {
    private double b;
    private double h;

    public Triangulo (double b, double h){
        this.b = b;
        this.h = h;
    }

    @Override
    public double calcularArea(){
        return (b * h) / 2;
    }
}
