package desafio.nivel03.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "Usuario03")
public class Usuario03 {

	// 1️ Marque a classe como entidade

	// 2️ Crie o id como chave primária com geração automática

	// 3️ Crie os atributos básicos (nome, email)

	// 4️ Crie uma lista de pedidos:
//	     List<Pedido> pedidos;

	// 5️ Configure o relacionamento:
//	     - Um usuário tem muitos pedidos
//	     - Use @OneToMany
//	     - mappedBy deve apontar para o atributo da classe Pedido

	// 6️ Configure o fetch como LAZY

	// 7️ Configure cascade APENAS para:
//	     - PERSIST
//	     - MERGE

	// 8️ Inicialize a lista no construtor

	// 9️ Crie métodos auxiliares:
//	     - adicionarPedido(Pedido pedido)
//	     - removerPedido(Pedido pedido)

	// ! NÃO coloque @JoinColumn aqui

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
	@Column(nullable = false, length = 250, unique = true)
	private String email;
	
	@OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	private List<Pedido> pedidos = new ArrayList<>();
	
	public Usuario03() {
		
	}

	public Usuario03(String nome, String email) {
		super();
		this.nome = nome;
		this.email = email;
		
	}

	public void addPedido(Pedido pedido) {
		pedido.setUsuario(this);
		this.pedidos.add(pedido);
	}
	
	public void removPedido(Pedido pedido) {
		pedido.setUsuario(null);
		this.pedidos.remove(pedido);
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

	public List<Pedido> getPedidos() {		
		return pedidos;
	}

	public void setPedidos(List<Pedido> pedidos) {
		this.pedidos = pedidos;
	}
	
	
	
}
