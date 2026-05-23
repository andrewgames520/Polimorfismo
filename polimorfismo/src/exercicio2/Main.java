package exercicio2;

public class Main {

	 public static void main(String[] args) {
	
		Animal[] animais = new Animal[3];
		animais[0]= new Cachorro();
		animais[1]= new Gato();
		animais[2]= new Vaca();
		animais[0].setNome("Bartolomeu");
		animais[1].setNome("Cocaina");
		animais[2].setNome("IntegralDoLeite");
         for (Animal animal : animais) {
             animal.emitirSom();
         }
		
		
	}

}
