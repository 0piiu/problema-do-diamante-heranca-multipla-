package devices;

public @interface Anotation {

	/*
	 * a heranca multipla pode gerar o problema do diamante: uma ambiguidade causada
	 * pela existencia do metodo em mais de uma superclasse
	 * 
	 * 
	 * a heranca multipla nao e permitida em muitas linguaens inclusive no java!
	 * isso se da por conta que a heranca multipla pode causar ambiguidade em um
	 * sistema. oque é permitido é a implementacao de mais de uma interface
	 * 
	 * 
	 * 
	 * Para nao fazermos uso da heranca multipla usamos diferentes íntefaces, assim evita o reuso e a ambiguidade
	 * 
	 * 
	 * 
	 */
}
