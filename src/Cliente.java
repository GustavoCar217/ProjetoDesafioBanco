
public class Cliente {

	private String nome;
	private String cpf;
	
	



	public Cliente(String nome, String cpf) {
		super();
		this.nome = nome;
		this.cpf = cpf;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		if(nome == null || nome.trim().isEmpty()) {
			throw new IllegalArgumentException("Nome não pode ser vazio. ");
			
		}
		this.nome = nome;
	}


	public String getCpf() {
		return cpf;
	}


	public void setCpf(String cpf) {
		if(cpf == null || cpf.length() != 11) {
			throw new IllegalArgumentException("CPF inválido. ");
		}
			
		this.cpf = cpf;
	}
	
	
}