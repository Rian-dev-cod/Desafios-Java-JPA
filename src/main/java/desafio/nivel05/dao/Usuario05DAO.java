package desafio.nivel05.dao;

import java.util.List;

import javax.persistence.EntityManager;

import desafio.nivel05.model.Usuario05;

public class Usuario05DAO {

	private int pagina;
	private int tamanho;

	
	public void criar(EntityManager em ,Usuario05 user) {
		em.persist(user);
	}
	
	public Usuario05 buscarPorID(EntityManager em, Long id) {
		return em.find(Usuario05.class, id);
	}
	
	public void remove(EntityManager em, Long id) {
		em.remove(buscarPorID(em, id));
	}
	
	public List<Usuario05> lista(EntityManager em,int pagina, int tamanho){
		List<Usuario05> usuarios = 
				em.createQuery("SELECT u FROM Usuario05 u ORDER BY u.id",Usuario05.class)
				.setFirstResult(pagina * tamanho)
				.setMaxResults(tamanho)
				.getResultList();
		return usuarios;
	}
	
}
