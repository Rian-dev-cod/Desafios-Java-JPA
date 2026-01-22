package desafio.nivel05.service;

import java.util.List;

import javax.persistence.EntityManager;

import desafio.nivel05.dao.Usuario05DAO;
import desafio.nivel05.dto.Usuario05ResponseDTO;
import desafio.nivel05.dto.Usuario05ResumoDTO;
import desafio.nivel05.model.Usuario05;
import desafio.nivel05.util.JPAUtil;

public class Usuario05Service {

	Usuario05DAO userDAO;
	
	public Usuario05Service() {
		this.userDAO = new Usuario05DAO();
	}
	
	public void criarUsuario(Usuario05ResumoDTO dto) {
		
		EntityManager em = JPAUtil.getEntityManager();
		
		Usuario05 user = new Usuario05();
		user.setNome(dto.getNome());
		user.setEmail(dto.getEmail());
		
		try {
			em.getTransaction().begin();
			userDAO.criar(em, user);
			em.getTransaction().commit();
			
		} catch (Exception e) {
			if(em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
		}finally {
			em.close();
		}
		
	}
	
	public Usuario05ResponseDTO buscarPorID(Long id) {

	    EntityManager em = JPAUtil.getEntityManager();

	    try {
	        Usuario05 c = userDAO.buscarPorID(em, id);

	        return new Usuario05ResponseDTO(
	            c.getId(),
	            c.getNome(),
	            c.getEmail()
	        );

	    } finally {
	        em.close();
	    }
	}
	
	public void remov(Long id) {
		EntityManager em = JPAUtil.getEntityManager();		
		
		
		try {
			em.getTransaction().begin();
			
			userDAO.remove(em, id);
			em.getTransaction().commit();
			
			
		} catch (Exception e) {
			if(em.getTransaction().isActive()){
				em.getTransaction().rollback();
			}
		} finally {
			em.close();
		}
		
	}
	
	
	public List<Usuario05ResponseDTO> listPagina(int pagina, int tamanho) {

	    EntityManager em = JPAUtil.getEntityManager();

	    try {
	        List<Usuario05> users = userDAO.lista(em, pagina, tamanho);

	        return users.stream()
	            .map(u -> new Usuario05ResponseDTO(
	                u.getId(),
	                u.getNome(),
	                u.getEmail()
	            ))
	            .toList();

	    } finally {
	        em.close();
	    }
	}
	
	
}
