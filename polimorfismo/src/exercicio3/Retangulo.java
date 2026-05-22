package exercicio3;

public class Retangulo extends FormaGeometrica{
    private Double base;
    private Double altura;

    public Retangulo(Double base, Double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    Double calcularArea() {
        return base*altura;
    }
}
