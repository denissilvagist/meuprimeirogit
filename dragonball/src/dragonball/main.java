package dragonball;
import javax.swing.*;
public class main {
	public static void main(String[] args) {
		String personagem = JOptionPane.showInputDialog(null,"Digite um personagem do dragon ball");
		String nomeImagem = "";
		String Origem = "";
		switch(personagem) {
			case "Goku":
				Origem = "Planeta Sayajin";
				nomeImagem = "src/imagens/goku-icone.png";
				break;
			case "Piccolo":
				Origem = "Planeta Namekuseijin";
				nomeImagem = "src/imagens/Piccolo-icone.png";
				break;
			case "Vegeta":
				Origem = "Planeta Sayajin";
				nomeImagem = "src/imagens/vegeta-icone.png";
				break;
			case "Bulma":
				Origem = "Planeta Terra";
				nomeImagem = "src/imagens/bulma-icone.png";
				break;
			case "Kuririn":
				Origem = "Planeta Terra";
				nomeImagem = "src/imagens/kuririn-icone.png";
				break;
			default:
				Origem = "Desconhecida";
				nomeImagem = "src/imagens/default.png";
		}
		ImageIcon icone = new ImageIcon(nomeImagem);
		JOptionPane.showConfirmDialog(null, "Personagem: "+personagem+"\n"+"Origem: "+Origem,
				"Descrição",JOptionPane.DEFAULT_OPTION,JOptionPane.QUESTION_MESSAGE,icone);
				
		
	}

}
