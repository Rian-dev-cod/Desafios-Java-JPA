package desafio.nivel05.dto;

public class Usuario05ResumoDTO {

	
	String nome;
	
	String email;
	
	public Usuario05ResumoDTO() {
		
	}

	public Usuario05ResumoDTO(String nome, String email) {
		super();
		this.nome = nome;
		this.email = email;
	}


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	
	
}
