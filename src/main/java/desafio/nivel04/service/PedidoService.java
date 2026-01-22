package desafio.nivel04.service;

import javax.persistence.EntityManager;

import desafio.nivel04.dao.Pedido04DAO;
import desafio.nivel04.model.Pedido04;
import desafio.nivel04.util.JPAUtil;

public class PedidoService {

	
	Pedido04DAO pedidoDAO = new Pedido04DAO();
	
	
	
	public void criarPedido(Pedido04 pedido) {
		

	    EntityManager em = JPAUtil.getEntityManager();
	    
	    
		try {
			em.getTransaction().begin();
			pedidoDAO.criar(em, pedido);
			em.getTransaction().commit();
			
			
		} catch (Exception e) {
			
			if(em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			

		}finally {
			em.close();
		}
		
		
		
	}
	
}
