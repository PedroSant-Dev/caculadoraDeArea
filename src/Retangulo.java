    public class Retangulo extends Figura {
    private double base;
    private double altura;

    public Retangulo (double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override // sobrescrevendo a função.
        public double calcularArea (){
        return base * altura;
    }
}
