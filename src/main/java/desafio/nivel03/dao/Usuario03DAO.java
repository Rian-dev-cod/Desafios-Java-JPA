package desafio.nivel03.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import desafio.nivel03.model.Pedido;
import desafio.nivel03.model.Usuario03;

public class Usuario03DAO {
	// 1️ Crie método para salvar Usuario com pedidos

	// 2️ Inicie transação

	// 3️ Salve apenas o Usuario
//	     (os pedidos devem ser salvos via cascade)

	// 4️ Faça commit

	// 5️ Crie método para buscar Usuario pelo ID

	// 6️ Acesse a lista de pedidos APÓS o find
	// ! Observe o comportamento do LAZY

	private static EntityManagerFactory emf;
	private EntityManager em;
	
	static {
		emf = Persistence.createEntityManagerFactory("desafio_jpa");
	}
	
	public Usuario03DAO() {
		em = emf.createEntityManager();
	}
	
	public void criarUsuarioPedido(String nome, String email, double valor) {
		em.getTransaction().begin();
		Usuario03 user = new Usuario03(nome, email);
		Pedido pedido = new Pedido(user,valor);
		user.addPedido(pedido);
		
		em.persist(user);
		
		em.getTransaction().commit();
		
	}
	
	public void atualizarUsuario(Usuario03 user) {
		em.getTransaction().begin();
		em.merge(user);
		em.getTransaction().commit();
		
	}
	
	public void criarUsuario(Usuario03 user) {
		em.getTransaction().begin();
		em.persist(user);
		em.getTransaction().commit();
	}
	
	public List<Usuario03> listUsuario(){
		
		List<Usuario03> users = em.createQuery("select u from Usuario03 u", Usuario03.class)
				.getResultList();
		
		users.forEach(u ->  
			System.out.println(
					"\nID:" + u.getId() +
					"\n | Usuario: " + u.getNome() +
					"\n | Email: " + u.getEmail()
					)
				);
	
		return users;
	}
	
	public Usuario03 buscaPorID(Long id) {
		return em.find(Usuario03.class, id);		
	}
	
	public void fechar() {
		em.close();
	}
	
	
	
}
