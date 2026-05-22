package exercicio3;

public class Circulo extends FormaGeometrica{
    private Double raio;

    public Circulo(Double raio) {
        this.raio = raio;
    }

    @Override
    Double calcularArea() {
        return Math.PI*Math.pow(raio,2);
    }
}
