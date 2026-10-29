package javaarquivosvotacao;

import javax.swing.*;
import java.io.*;

public class MenuIndicadores {
	public void MenuMostrarIndicadores(Votacao[] v) throws IOException {
		
	ClasseMetodos m = new ClasseMetodos();
        int opc = 0;
        
        while(opc != 9) {
        	opc = Integer.parseInt(JOptionPane.showInputDialog("Estatisticas de Votação \n"
                                                                + "1 - Quantidade Eleitores por Seção \n"
                                                                + "2 - Seção com Maior e Menor número de Eleitores\n"
                                                                + "3 - Quantidade de votos por candidato\n"
                                                                + "4 - 10 Primeiros Colocados\n"
                                                                + "9 - Finaliza consulta"));
            switch (opc) {
                case 1:
                	m.PQntSecao(v);
                    break;
                    
                case 2:
                	m.PMaiorMenorSecao(v);
                    break;
                    
                case 3:
                	m.PVotosCandidato(v);
                    break;
                    
                case 4:
                	m.PMaisVotos(v);
                    break;
                    
                case 9:
                    JOptionPane.showMessageDialog(null, "Saindo...");
                    System.exit(0);
                    break;
                    
                default:
                    JOptionPane.showMessageDialog(null, "Opcao Invalida!");
            }
        }
	}
}
