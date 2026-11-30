package formularios;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class PainelFundo extends JPanel {
	private Image imagem;

	public PainelFundo(String caminhoImagem) {
		java.net.URL url = getClass().getResource(caminhoImagem);
		if (url != null) {
			this.imagem = new ImageIcon(url).getImage();
		} else {
			System.out.println("Imagem não encontrada no caminho: " + caminhoImagem);
		}
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (imagem != null) {
			g.drawImage(imagem, 0, 0, getWidth(), getHeight(), this);
		}
	}
}