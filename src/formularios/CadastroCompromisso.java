package formularios;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import DAO.CadastroLocalDao;
import DAO.CompromissoDao;
import DAO.ContatoDao;
import entidades.CadastroLocal;
import entidades.Compromisso;
import entidades.Contato;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;

public class CadastroCompromisso extends JFrame {

	private PainelFundo contentPane;
	private JComboBox<Contato> cbContato;
	private JComboBox<CadastroLocal> cbLocal;
	private JDateChooser txtData;
	private JTextField txtHora;
	private JTextField txtObservacao;
	private JTable tableCompromissos;

	public CadastroCompromisso() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 757, 456);
		setLocationRelativeTo(null);

		contentPane = new PainelFundo("/imagens/fundo.png");
		setContentPane(contentPane);

		JLabel lblTitulo = new JLabel("Cadastro de Compromisso");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("Segoe UI", Font.ITALIC, 24));

		JLabel lblContato = new JLabel("Contato");
		lblContato.setForeground(Color.WHITE);

		cbContato = new JComboBox<>();

		JLabel lblLocal = new JLabel("Local");
		lblLocal.setForeground(Color.WHITE);

		cbLocal = new JComboBox<>();

		JLabel lblData = new JLabel("Data");
		lblData.setForeground(Color.WHITE);

		txtData = new JDateChooser();
		txtData.setDateFormatString("dd/MM/yyyy");
		txtData.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		txtData.getJCalendar().setWeekOfYearVisible(false); // Remove a coluna 49, 50, 51...
		txtData.getJCalendar().setTodayButtonVisible(true); // Adiciona botão "Hoje" no rodapé
		txtData.getJCalendar().setTodayButtonText("Hoje");

		JLabel lblHora = new JLabel("Hora");
		lblHora.setForeground(Color.WHITE);

		txtHora = new JTextField();
		txtHora.setColumns(10);

		JLabel lblObservacao = new JLabel("Observação");
		lblObservacao.setForeground(Color.WHITE);

		txtObservacao = new JTextField();
		txtObservacao.setColumns(10);

		JButton btnGravar = new JButton("Gravar");
		btnGravar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (cbContato.getSelectedItem() == null || cbLocal.getSelectedItem() == null) {
					JOptionPane.showMessageDialog(rootPane, "Selecione um contato e um local.");
					return;
				}
				if (txtData.getDate() == null || txtHora.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(rootPane, "Informe a data e a hora do compromisso.");
					return;
				}

				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				String dataFormatada = sdf.format(txtData.getDate());

				Compromisso comp = new Compromisso();
				comp.setContato((Contato) cbContato.getSelectedItem());
				comp.setLocal((CadastroLocal) cbLocal.getSelectedItem());
				comp.setData(dataFormatada);
				comp.setHora(txtHora.getText());
				comp.setObservacao(txtObservacao.getText());

				CompromissoDao dao = new CompromissoDao();
				if (dao.inserir(comp) != null) {
					JOptionPane.showMessageDialog(rootPane, "Compromisso cadastrado com sucesso!");
					txtData.setDate(null);
					txtHora.setText("");
					txtObservacao.setText("");
					// carregarTabela();
				}
			}
		});

		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				formularios.CadastroLocal telaLocal = new formularios.CadastroLocal();
				telaLocal.setVisible(true);
				dispose();
			}
		});

		JScrollPane scrollPane = new JScrollPane();

		JButton btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				carregarTabela();
			}
		});

		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(35)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 575, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addComponent(btnVoltar, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addComponent(lblContato)
								.addComponent(cbContato, 0, 235, Short.MAX_VALUE)
								.addComponent(lblLocal)
								.addComponent(cbLocal, 0, 235, Short.MAX_VALUE)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addComponent(lblData)
										.addComponent(txtData, GroupLayout.PREFERRED_SIZE, 135, GroupLayout.PREFERRED_SIZE))
									.addGap(15)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addComponent(lblHora)
										.addComponent(txtHora, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)))
								.addComponent(lblObservacao)
								.addComponent(txtObservacao)
								.addComponent(btnGravar, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE))
							.addGap(25)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
								.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 425, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnConsultar, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE))))
					.addContainerGap(37, Short.MAX_VALUE))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(15)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnVoltar))
					.addGap(20)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(lblContato)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(cbContato, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(10)
							.addComponent(lblLocal)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(cbLocal, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(10)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblData)
								.addComponent(lblHora))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
								.addComponent(txtData, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtHora, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(10)
							.addComponent(lblObservacao)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(txtObservacao, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(btnGravar))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 265, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(btnConsultar)))
					.addContainerGap(40, Short.MAX_VALUE))
		);

		tableCompromissos = new JTable();
		tableCompromissos.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] { "Contato", "Local", "Data", "Hora", "Observação" }
		));
		scrollPane.setViewportView(tableCompromissos);
		contentPane.setLayout(gl_contentPane);

		//Carrega apenas os combos na abertura; a tabela fica vazia até clicar em Consultar
		  carregarCombos();
		//carregarTabela();
	}

	private void carregarCombos() {
		cbContato.removeAllItems();
		List<Contato> contatos = new ContatoDao().consultar();
		for (Contato ct : contatos) {
			cbContato.addItem(ct);
		}

		cbLocal.removeAllItems();
		List<CadastroLocal> locais = new CadastroLocalDao().consultar1();
		for (CadastroLocal cl : locais) {
			cbLocal.addItem(cl);
		}
	}

	private void carregarTabela() {
		DefaultTableModel modelo = (DefaultTableModel) tableCompromissos.getModel();
		modelo.setRowCount(0);

		List<Compromisso> lista = new CompromissoDao().consultar();
		for (Compromisso comp : lista) {
			modelo.addRow(new Object[] {
				//comp.getId(),
				comp.getContato().getNome(),
				comp.getLocal().getEndereco(),
				comp.getData(),
				comp.getHora(),
				comp.getObservacao()
			});
		}
	}
}