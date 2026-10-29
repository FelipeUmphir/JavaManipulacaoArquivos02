package javaarquivosvotacao;

public class Votacao {
	int NumeroSecao;
	int NumeroCandidato;
	
	Votacao() {
		this(0, 0);
	}
	
	Votacao(
	int nsecao, 
	int ncandidato) {
		NumeroSecao = nsecao;
		NumeroCandidato = ncandidato;
		
	}
}