package exercicio1;

public class main {

	public static void main(String[] args) {
	
		Animal[] animais = new Animal[3];
		animais[0]= new Cachorro();
		animais[1]= new Gato();
		animais[2]= new Vaca();
		animais[1].setNome("Bartolomeu");
		animais[1].setNome("Cocaina");
		animais[2].setNome("IntegralDoLeite");
		for (int i = 0; i < animais.length; i++) {
			animais[i].emitirSom();
		}
		
		
	}

}
