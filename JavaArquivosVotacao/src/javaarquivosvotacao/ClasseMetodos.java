package javaarquivosvotacao;

import java.io.*;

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
	
        static String fileName = "ArquivoVotacao.txt";
        static BufferedReader ler;
        
        static {
            try { 
                ler = new BufferedReader(new FileReader(fileName));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

	public void PQntSecao(Votacao[] v) throws IOException {
            int [] q = new int[10];
            
            for (int i = 0; i < v.length; i++) {
    		v[i] = new Votacao();
    		
    		v[i].NumeroSecao = Integer.parseInt(ler.readLine());  		
    		v[i].NumeroCandidato = Integer.parseInt(ler.readLine());	
            }
    	
            ler.close();
            
            for (int i = 0; i < v.length; i++) {
                q[v[i].NumeroSecao] = q[v[i].NumeroSecao] + 1;
            }
            
            for (int i = 0; i < 10; i++) {
                System.out.println("Secao " + (i+1) + ": " + q[i] + " eleitores");
            }
	}
	
	public void PMaiorMenorSecao(Votacao[] v) {
		
	}
	
        
        static int[] c = new int[300];
	public void PVotosCandidato(Votacao[] v) throws IOException {
            
            for (int i = 0; i < v.length; i++) {
    		v[i] = new Votacao();
    		
    		v[i].NumeroSecao = Integer.parseInt(ler.readLine());  		
    		v[i].NumeroCandidato = Integer.parseInt(ler.readLine());	
            }
    	
            ler.close();
            
            for (int i = 0; i < v.length; i++) {
                c[v[i].NumeroCandidato] = c[v[i].NumeroCandidato] + 1;
            }
            
            for (int i = 0; i < 10; i++) {
                System.out.println("Candidato " + (i+1) + ": " + c[i] + " votos");
            }
	}
	
	public void PMaisVotos(Votacao[] v) {
            int temp;

            for (int i = 0; i < c.length - 1; i++) {
                for (int j = 0; j < c.length - 1 - i; j++) {

                    if (c[j] > c[j + 1]) {
                        temp = c[j];
                        c[j] = c[j + 1];
                        c[j + 1] = temp;
                    }

                }
            }
            
            for (int i = 0; i < 10; i++) {
                System.out.println("Candidato");
            }
        }
}
