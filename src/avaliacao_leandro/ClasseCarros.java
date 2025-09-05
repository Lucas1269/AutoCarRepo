package avaliacao_leandro;

public class ClasseCarros extends ClasseAutomotores {
	int quantidadePortasAt;
	
	
	public ClasseCarros(String corPar, String tipoPar, String modeloPar, String marcaPar) {
		
		super(corPar, tipoPar, marcaPar, modeloPar );
		
	}

	public int pegarQuantidadePorta() {
		return quantidadePortasAt;
	}

	public void pegarQuantidadePorta(int quantidadePortasPar) {
		this.quantidadePortasAt = quantidadePortasPar;
	}
}
