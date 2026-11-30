package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import entidades.CadastroLocal;
import interfaces.ICRUDcadastroLocal;
import utils.ConectaDB;

public class CadastroLocalDao implements ICRUDcadastroLocal {

	@Override
	public CadastroLocal inserir(CadastroLocal cl) {
		try {
			String sql = "insert into tb_CadastroLocal (nome, endereco, responsavel, telefone, email) "
					+ "values (?,?,?,?,?)";
			PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
			stm.setString(1, cl.getNome());
			stm.setString(2, cl.getEndereco());
			stm.setString(3, cl.getResponsavel());
			stm.setString(4, cl.getTelefone());
			stm.setString(5, cl.getEmail());
			stm.execute();
			return cl;
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(null, ex.getMessage());
			return null;
		}
	}

	@Override
	public CadastroLocal alterar1 (CadastroLocal cl) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public void deletar1(int id) {
		 throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public CadastroLocal consulta1(int id) {
		 throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public List<CadastroLocal> consultar1() {
		List<CadastroLocal> locais = new ArrayList<>();
		try {
			String sql = "select * from tb_cadastrolocal";
			PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
			ResultSet rs = stm.executeQuery();
			while (rs.next()) {
				CadastroLocal cl = new CadastroLocal();
				cl.setId(rs.getInt("id"));
				cl.setNome(rs.getString("nome"));
				cl.setEndereco(rs.getString("endereco"));
				cl.setResponsavel(rs.getString("responsavel"));
				cl.setTelefone(rs.getString("telefone"));
				cl.setEmail(rs.getString("email"));
				locais.add(cl);
			}
		} catch (SQLException ex) {
			JOptionPane.showMessageDialog(null, ex.getMessage());
		}
		return locais;
	}
	
}
