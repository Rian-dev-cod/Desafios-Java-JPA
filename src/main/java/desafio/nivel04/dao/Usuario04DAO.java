package desafio.nivel04.dao;

import javax.persistence.EntityManager;

import desafio.nivel04.model.Usuario04;

public class Usuario04DAO {

	
	public void salvar(EntityManager em, Usuario04 user) {
		em.persist(user);
	}
	
	
	public Usuario04 buscarPorID(EntityManager em, Long id) {
		return em.find(Usuario04.class, id);
	}
	
	
	
	
}
