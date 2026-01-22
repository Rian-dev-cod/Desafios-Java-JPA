package desafio.nivel02.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "usuario_02")
public class Usuario02 {

	// 1️ Marque a classe como entidade JPA
	// 2️ Defina o nome da tabela no banco

	// 3️ Crie o atributo id (Long)
//	     - Chave primária
//	     - Geração automática

	// 4️ No atributo nome:
//	     - Não pode ser nulo
//	     - Tamanho máximo: 100

	// 5️ No atributo email:
//	     - Não pode ser nulo
//	     - Deve ser único
//	     - Tamanho máximo: 150

	// 6️ Crie um atributo:
//	     private String dominioEmail;

	// 7️ Marque esse atributo para NÃO ser persistido no banco

	// 8️ Crie um método que:
//	     - Extraia o domínio do email
//	     - Retorne null se o email for inválido
//	     - Exemplo: "teste@gmail.com" → "gmail.com"

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 100)
	private String nome;

	@Column(nullable = false, length = 150, unique = true)
	private String email;

	@Transient
	private String dominioEmail;

	public Usuario02() {

	}

	public Usuario02(String nome, String email) {

		this.nome = nome;
		this.email = email;
	}

	public String getDominioEmail() {
		if (email == null || !email.contains("@")) {
			return null;
		}
		return email.substring(email.indexOf("@") + 1);
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public void setDominioEmail(String dominioEmail) {
		this.dominioEmail = dominioEmail;
	}

	
	
	
}
