package javaarquivosvotacao;

import javax.swing.*;
import java.io.*;

public class MenuSistemaVotacao {
	public static void main(String[] args) throws IOException {		
		
	Votacao[] votacao = new Votacao[200];
        ClasseMetodos m = new ClasseMetodos();
        MenuIndicadores menu = new MenuIndicadores();
        int opc = 0;
        
        while(opc != 9) {
        	opc = Integer.parseInt(JOptionPane.showInputDialog("Sistema de Votacao\n"
                                                                + "1 - Carregar Seção/Número Eleitor \n"
                                                                + "2 - Classificar por Seção\n"
                                                                + "3 - Gravar Registros\n"
                                                                + "4 - Mostrar Indicadores\n"
                                                                + "9 - Finaliza"));
            switch (opc) {
                case 1:
                	votacao = m.FCadastraVotacao(votacao);
                    break;
                    
                case 2:
                	votacao = m.FClassificaSecao(votacao);
                    break;
                    
                case 3:
                	votacao = m.FGravaVotacao(votacao);
                    break;
                    
                case 4:
                	menu.MenuMostrarIndicadores(votacao);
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
