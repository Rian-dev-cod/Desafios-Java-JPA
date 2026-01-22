package desafio.nivel05.dto;

public class Usuario05ResponseDTO{

    private Long id;
    private String nome;
    private String email;

    public Usuario05ResponseDTO() {}

    public Usuario05ResponseDTO(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

	@Override
	public String toString() {
		return " [id=" + id + ", nome=" + nome + ", email=" + email + "]";
	}
    
    
    
}

