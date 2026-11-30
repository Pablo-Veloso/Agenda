package DAO;

import entidades.CadastroLocal;
import entidades.Compromisso;
import entidades.Contato;
import interfaces.ICRUDcompromisso;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class CompromissoDao implements ICRUDcompromisso {

	@Override
    public Compromisso inserir(Compromisso comp) {
        try {
            String sql = "INSERT INTO tb_compromissos (id_contato, id_local, data, hora, observacao) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, comp.getContato().getId());
            stm.setInt(2, comp.getLocal().getId());
            stm.setString(3, comp.getData());
            stm.setString(4, comp.getHora());
            stm.setString(5, comp.getObservacao());
            stm.execute();
            return comp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar compromisso: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> lista = new ArrayList<>();
        try {
            // O INNER JOIN busca o nome do contato e o nome do local pelas chaves estrangeiras
            String sql = "SELECT c.id, c.data, c.hora, c.observacao, "
                       + "ct.id AS id_contato, ct.nome AS nome_contato, "
                       + "l.id AS id_local, l.nome AS nome_local "
                       + "FROM tb_compromissos c "
                       + "INNER JOIN tb_contatos ct ON c.id_contato = ct.id "
                       + "INNER JOIN tb_cadastrolocal l ON c.id_local = l.id";
            
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            
            while (rs.next()) {
                Contato ct = new Contato();
                ct.setId(rs.getInt("id_contato"));
                ct.setNome(rs.getString("nome_contato"));
                
                CadastroLocal cl = new CadastroLocal();
                cl.setId(rs.getInt("id_local"));
                cl.setNome(rs.getString("nome_local"));
                
                Compromisso comp = new Compromisso();
                comp.setId(rs.getInt("id"));
                comp.setContato(ct);
                comp.setLocal(cl);
                comp.setData(rs.getString("data"));
                comp.setHora(rs.getString("hora"));
                comp.setObservacao(rs.getString("observacao"));
                
                lista.add(comp);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar compromissos: " + ex.getMessage());
        }
        return lista;
    }
}