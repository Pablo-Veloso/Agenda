package entidades;

public class CadastroLocal {
	
	private int id;
	private String nome;
	private String endereco;
	private String responsavel;
	private String telefone;
	private String email;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public String getResponsavel() {
		return responsavel;
	}
	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	/**
	 * ESSE METODO VAI REFLETIR NA TELA DE COMPROMISSO
	 * O RETURN ENDERECO VAI RETORNAR OS ENDERECOS CADASTRADOS NO CAMPO LOCAL
	 */
	@Override
	public String toString() {
	    return this.endereco;
	}

}
