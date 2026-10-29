public class ClasseMetodos {
	public Votacao[] FCadastraVotacao(Votacao[] v) {
		int min = 0;
		int max = 300;
		
		for (int i = 0; i < v.length; i++) {
			v[i].NumeroSecao = (int) (Math.random() * 10);
			v[i].NumeroCandidato = (int) ((Math.random() * (max - min + 1)) + min);
		}
		
		return v;
	}
	
	public Votacao[] FClassificaSecao(Votacao[] v) {
		return v;
	}
	
	public Votacao[] FGravaVotacao(Votacao[] v) {
		return v;
	}
	
	public void PQntSecao(Votacao[] v) {
		
	}
	
	public void PMaiorMenorSecao(Votacao[] v) {
		
	}
	
	public void PVotosCandidato(Votacao[] v) {
		
	}
	
	public void PMaisVotos(Votacao[] v) {
		
	}
}
