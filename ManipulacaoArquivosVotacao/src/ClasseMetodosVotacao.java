import java.io.*;

public class ClasseMetodosVotacao {
	public Votacao[] FCadastraVotacao(Votacao[] v) {
		int min = 0;
		int max = 300;
		
		for (int i = 0; i < v.length; i++) {
			v[i].NumeroSecao = (int) (Math.random() * 10);
			v[i].NumeroCandidato = (int) ((Math.random() * (max - min + 1)) + min);
		}
		
		System.out.println("Votos Cadastrados!");
		return v;
	}
	
	public Votacao[] FClassificaSecao(Votacao[] v) {
        int temp;

        for (int i = 0; i < v.length - 1; i++) {
            for (int j = 0; j < v.length - 1 - i; j++) {

                if (v[j].NumeroSecao > v[j + 1].NumeroSecao) {
                    temp = v[j].NumeroSecao;
                    v[j].NumeroSecao = v[j + 1].NumeroSecao;
                    v[j + 1].NumeroSecao = temp;
                }

            }
        }
        
        System.out.println("Votos Classificados!");
        return v;
	}

	public Votacao[] FGravaVotacao(Votacao[] v) throws IOException{
		String fileName = "ArquivoVotacao.txt";		
	    BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
	        
	    for (int i = 0; i < v.length; i++) {
	    	writer.write(Integer.toString(v[i].NumeroSecao) 
	            + "\n" + Integer.toString(v[i].NumeroCandidato));
	        writer.newLine();
	     }
	        
	     writer.close();
	     System.out.println("Dados gravados no arquivo!");
	        
	     return v;
	}
}