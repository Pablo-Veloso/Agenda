package interfaces;


import java.util.List;

import entidades.CadastroLocal;

public interface ICRUDcadastroLocal {
	CadastroLocal inserir (CadastroLocal cl);
	CadastroLocal alterar1 (CadastroLocal cl);
	void deletar1(int id);
	CadastroLocal consulta1(int id);
	List<CadastroLocal> consultar1();

}
