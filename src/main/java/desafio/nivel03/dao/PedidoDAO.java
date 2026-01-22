package desafio.nivel03.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import desafio.nivel03.model.Pedido;
import desafio.nivel03.model.Usuario03;

public class PedidoDAO {

	// 1️ Crie um DAO para Pedido

	// 2️ Crie método para buscar pedidos por usuário

	// 3️ Use JPQL:
//	     select p from Pedido p where p.usuario.id = :id

	// 4️ Retorne lista de pedidos

	
	private static EntityManagerFactory emf;
	private EntityManager em;
	
	static {
		emf = Persistence.createEntityManagerFactory("desafio_jpa");
	}
	
	public PedidoDAO() {
		em = emf.createEntityManager();
	}
	
	
	public void criarPedido(Usuario03 user, double valor) {
		em.getTransaction().begin();
		Pedido pedido = new Pedido(user , valor);
		em.persist(pedido);
		em.getTransaction().commit();
	}
	
	public void criarPedido(double valor) {
		em.getTransaction().begin();
		Pedido pedido = new Pedido(valor);
		em.persist(pedido);
		em.getTransaction().commit();
	}
	
	
	public List<Pedido> listPedido(Long id){
		
		List<Pedido> pedidos = em.createQuery("select p from Pedido p where p.usuario.id = :id", Pedido.class)
				.setParameter("id", id).getResultList();
		
		pedidos.forEach(p -> 
			System.out.println(
					"\n ID: " + p.getId() +
					"\n | Usuario: " + p.getUsuario().getNome() +
					"\n | Data: " + p.getData() +
					"\n | Total: " + p.getValorTotal()
					
					)
			
				);
		return pedidos;
	}
	
	
	public Pedido pedidoID(Long id) {
		return em.find(Pedido.class, id);
	}
	
	public void fechar() {
		em.close();
	}
	
	
}
