package desafio.nivel04.service;

import javax.persistence.EntityManager;

import desafio.nivel04.dao.Usuario04DAO;
import desafio.nivel04.model.Usuario04;
import desafio.nivel04.util.JPAUtil;

public class UsuarioService {

	
	private Usuario04DAO usuarioDAO = new Usuario04DAO();
	
	
	public void cadastrarUsuario(Usuario04 usuario) {

	    EntityManager em = JPAUtil.getEntityManager();
		
		try {
            // 1️ abre transação
            em.getTransaction().begin();

            // 2️ chama DAO
            usuarioDAO.salvar(em, usuario);

            // 3️ commit
            em.getTransaction().commit();

        } catch (Exception e) {

            // 4️ rollback em caso de erro
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e; // repassa erro

        } finally {
            // 5️ SEMPRE fecha
            em.close();
        }
		
	}
	
	
}
