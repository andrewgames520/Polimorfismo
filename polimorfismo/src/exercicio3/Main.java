package exercicio3;

public class Main {
    /*Exercício 3 — Formas geométricas

Nível: básico/intermediário
Conceitos: classe abstrata, método abstrato, polimorfismo.

Crie uma classe abstrata FormaGeometrica com o método abstrato:

double calcularArea();

Depois, crie as classes:

Retangulo
Circulo
Triangulo

Cada classe deve implementar o cálculo de área correspondente.

No main, crie um vetor de FormaGeometrica e armazene diferentes formas.

Depois, percorra o vetor e exiba a área de cada uma.

Regras:
    Retangulo: base × altura;
    Circulo: π × raio²;
    Triangulo: base × altura / 2.
Objetivo do exercício: praticar o uso de uma classe abstrata como tipo comum para diferentes objetos.*/
    public static void main(String[] args) {
        FormaGeometrica retangulo = new Retangulo(10., 5.);
        FormaGeometrica circulo = new Circulo(5.);
        FormaGeometrica triangulo = new Triangulo(8., 4.);
        //calculo das areas
        System.out.println(retangulo.calcularArea());
        System.out.println(triangulo.calcularArea());
        System.out.println(circulo.calcularArea());
    }
}
