package desafio.nivel03.model;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "pedido")
public class Pedido {

	// 1️ Marque a classe como entidade

	// 2️ Crie o id como chave primária com geração automática

	// 3️ Crie atributos básicos:
//	     - dataPedido
//	     - valorTotal

	// 4️ Crie o relacionamento com Usuario:
//	     - Muitos pedidos pertencem a um usuário
//	     - Use @ManyToOne

	// 5️ Configure fetch como EAGER (apenas para aprendizado)

	// 6️ Configure @JoinColumn:
//	     - Nome da coluna: usuario_id
//	     - nullable = false

	// ! Aqui está o DONO do relacionamento

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "usuario_id")
	private Usuario03 usuario;
	
	private Date data;
	
	private double valorTotal;

	public Pedido() {
		this.data = new Date();
	}

	public Pedido(double valorTotal) {
		this();
		this.valorTotal = valorTotal;
	}
	
	public Pedido(Usuario03 usuario, double valorTotal) {
		this();
		this.usuario = usuario;
		this.valorTotal = valorTotal;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Usuario03 getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario03 usuario) {
		this.usuario = usuario;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(double valorTotal) {
		this.valorTotal = valorTotal;
	}
	
	
	
	
	
	
}


