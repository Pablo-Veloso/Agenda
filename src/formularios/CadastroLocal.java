package formularios;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import DAO.CadastroLocalDao;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class CadastroLocal extends javax.swing.JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textNome;
	private JTextField textEndereco;
	private JTextField textResponsavel;
	private JTextField textCelular;
	private JTextField textEmail;

	/**
	 * Create the frame.
	 */
	public CadastroLocal() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 757, 456);
		setLocationRelativeTo(null);
		contentPane = new PainelFundo("/imagens/fundo.png");
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel JlabelNome = new JLabel("Nome");
		JlabelNome.setForeground(Color.WHITE);
		JlabelNome.setBounds(57, 104, 89, 14);
		contentPane.add(JlabelNome);
		
		JLabel JlabelCadastroLocal = new JLabel("Cadastro Local");
		JlabelCadastroLocal.setForeground(Color.WHITE);
		JlabelCadastroLocal.setHorizontalAlignment(SwingConstants.CENTER);
		JlabelCadastroLocal.setBounds(10, 11, 671, 66);
		JlabelCadastroLocal.setFont(new Font("Tahoma", Font.ITALIC, 24));
		JlabelCadastroLocal.setBackground(Color.DARK_GRAY);
		contentPane.add(JlabelCadastroLocal);
		
		textNome = new JTextField();
		textNome.setBounds(57, 119, 282, 31);
		contentPane.add(textNome);
		textNome.setColumns(10);
		
		JLabel JlabelEndereço = new JLabel("Endereço");
		JlabelEndereço.setForeground(Color.WHITE);
		JlabelEndereço.setBounds(57, 155, 89, 14);
		contentPane.add(JlabelEndereço);
		
		textEndereco = new JTextField();
		textEndereco.setBounds(57, 169, 282, 31);
		contentPane.add(textEndereco);
		textEndereco.setColumns(10);
		
		JLabel JlabelResponsavel = new JLabel("Responsavel");
		JlabelResponsavel.setForeground(Color.WHITE);
		JlabelResponsavel.setBounds(57, 203, 89, 14);
		contentPane.add(JlabelResponsavel);
		
		textResponsavel = new JTextField();
		textResponsavel.setBounds(57, 217, 282, 31);
		contentPane.add(textResponsavel);
		textResponsavel.setColumns(10);
		
		JLabel JlabelCelular = new JLabel("Celular");
		JlabelCelular.setForeground(Color.WHITE);
		JlabelCelular.setBounds(57, 251, 89, 14);
		contentPane.add(JlabelCelular);
		
		textCelular = new JTextField();
		textCelular.setBounds(57, 265, 282, 31);
		contentPane.add(textCelular);
		textCelular.setColumns(10);
		
		JLabel Jlabelemail = new JLabel("E-mail");
		Jlabelemail.setForeground(Color.WHITE);
		Jlabelemail.setBounds(57, 304, 89, 14);
		contentPane.add(Jlabelemail);
		
		textEmail = new JTextField();
		textEmail.setBounds(57, 318, 282, 31);
		contentPane.add(textEmail);
		textEmail.setColumns(10);
		
		JButton Jbutton_Gravar = new JButton("Gravar");
		
		Jbutton_Gravar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (textNome.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(rootPane, "O nome deve ser informado");
					return;
				}

				entidades.CadastroLocal cl = new entidades.CadastroLocal();
				cl.setNome(textNome.getText());
				cl.setEndereco(textEndereco.getText());
				cl.setResponsavel(textResponsavel.getText());
				cl.setTelefone(textCelular.getText());
				cl.setEmail(textEmail.getText());

				CadastroLocalDao dao = new CadastroLocalDao();
				dao.inserir(cl);
				JOptionPane.showMessageDialog(rootPane, "Local cadastrado com sucesso");

				textNome.setText("");
				textEndereco.setText("");
				textResponsavel.setText("");
				textCelular.setText("");
				textEmail.setText("");
			}
		});
		
		Jbutton_Gravar.setBounds(350, 322, 89, 23);
		contentPane.add(Jbutton_Gravar);
		
		JButton Jbutton_Voltar = new JButton("Voltar");
		Jbutton_Voltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new CadastroContato().setVisible(true);
				dispose();
				dispose(); // Fecha a tela de Local
			}
		});
		Jbutton_Voltar.setBounds(57, 383, 89, 23);
		contentPane.add(Jbutton_Voltar);
		
		JButton btnCompromisso = new JButton("Proximo");
		btnCompromisso.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastroCompromisso telaCompromisso = new CadastroCompromisso();
				telaCompromisso.setVisible(true);
				dispose(); // Fecha a tela de Local
			}
		});
		btnCompromisso.setBounds(642, 383, 89, 23);
		contentPane.add(btnCompromisso);

	}
}
