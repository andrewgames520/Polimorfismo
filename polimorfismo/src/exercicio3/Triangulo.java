package exercicio3;

public class Triangulo extends  FormaGeometrica{
    private Double base;
    private Double altura;

    public Triangulo(Double altura, Double base) {
        this.altura = altura;
        this.base = base;
    }

    @Override
    Double calcularArea() {
        return (base*altura)/2;
    }
}
