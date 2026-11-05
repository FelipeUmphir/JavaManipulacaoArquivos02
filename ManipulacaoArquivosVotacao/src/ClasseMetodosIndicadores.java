import java.io.*;

public class ClasseMetodosIndicadores {
    
    public Votacao[] LerArquivoVotacao(Votacao[] v) throws IOException {
    	String fileName = "ArquivoVotacao.txt";
        BufferedReader ler = new BufferedReader(new FileReader(fileName));;
    	
    	try {
		    for (int i = 0; i < v.length; i++) {
		    	v[i] = new Votacao();
					
				v[i].NumeroSecao = Integer.parseInt(ler.readLine());  		
				v[i].NumeroCandidato = Integer.parseInt(ler.readLine());	
		    }
			
		    ler.close();
		 
    	} catch (IOException e) {
			System.out.println("Erro ao ler o arquivo: " + e.getMessage());
		}
    	
		return v;
    }
    
	public void PQntSecao(Votacao[] v) throws IOException {
		int [] q = new int[10];
		
		LerArquivoVotacao(v);
		
		for (int i = 0; i < v.length; i++) {
		    q[v[i].NumeroSecao] = q[v[i].NumeroSecao] + 1;
		}
		        
		for (int i = 0; i < 10; i++) {
		    System.out.println("Secao " + (i+1) + ": " + q[i] + " eleitores");
		}
	}
	
	public void PMaiorMenorSecao(Votacao[] v) throws IOException {
		int[] s = new int[10];
		int maior = s[0], menor = s[0];
		int ma = 0, me = 0;
    	
    	LerArquivoVotacao(v);
    	
    	for (int i = 0; i < v.length; i++) {
    		s[v[i].NumeroSecao] = s[v[i].NumeroSecao] + 1;
    	}
    	
        for (int i = 1; i < s.length; i++) {
            if (s[i] > maior) {
                maior = s[i];
                ma = i;
            }
            
            if (s[i] < menor) {
                menor = s[i];
                me = i;
            }
        }
        
        System.out.println("Secao com mais eleitores: " + ma);
        System.out.println("Secao com m eleitores: " + me);
	}
	
	public void PVotosCandidato(Votacao[] v) throws IOException {
		int[] c = new int[300];
		
		LerArquivoVotacao(v);
		        
		for (int i = 0; i < v.length; i++) {
		    c[v[i].NumeroCandidato] = c[v[i].NumeroCandidato] + 1;
		}
		        
		for (int i = 0; i < 10; i++) {
		    System.out.println("Candidato " + (i+1) + ": " + c[i] + " votos");
		}
	    
	}
	
	public void PMaisVotos(Votacao[] v) throws IOException {
		Votacao[] c = new Votacao[300];
		int temp;
		
		LerArquivoVotacao(v);
        
		for (int i = 0; i < v.length; i++) {
		    c[v[i].NumeroCandidato].NumeroCandidato = c[v[i].NumeroCandidato].NumeroCandidato + 1;
		    c[i].NumeroSecao = i;
		}
	
	    for (int i = 0; i < c.length - 1; i++) {
	        for (int j = 0; j < c.length - 1 - i; j++) {
	        	if (c[j].NumeroCandidato > c[j + 1].NumeroCandidato) {
	        		temp = c[j].NumeroCandidato;
	                c[j].NumeroCandidato = c[j + 1].NumeroCandidato;
	                c[j + 1].NumeroCandidato = temp;
	            }
	        }
	    }
	        
	    for (int i = 0; i < 10; i++) {
	    	System.out.println("Candidato" + (c[i].NumeroSecao + 1) + ": " + c[i].NumeroCandidato + " votos");
	    }
	}
}
