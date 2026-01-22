package desafio.nivel04.dao;

import javax.persistence.EntityManager;

import desafio.nivel04.model.Pedido04;

public class Pedido04DAO {

	
	public void criar(EntityManager em, Pedido04 pedido) {
		
		em.persist(pedido);
		
	}
	
}
