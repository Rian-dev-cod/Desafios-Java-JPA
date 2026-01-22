package desafio.nivel01.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import desafio.nivel01.model.Usuario;

public class UsuarioDAO {

	private static EntityManagerFactory emf;

	private EntityManager em;

	static {
		emf = Persistence.createEntityManagerFactory("desafio_jpa");
	}

	public UsuarioDAO() {
		em = emf.createEntityManager();
	}

	public void salvar(Usuario usuario) {
		em.getTransaction().begin();
		em.persist(usuario);
		em.getTransaction().commit();
	}

	public Usuario buscarPorID(Long id) {
		return em.find(Usuario.class, id);
	}

	public List<Usuario> listaUsuario() {
		List<Usuario> usuarios = em.createQuery("select u from Usuario u", Usuario.class).getResultList();

		usuarios.forEach(u -> System.out.println(u.getId() + " - " + u.getNome() + " | " + u.getEmail()));

		return usuarios;
	}

	public Usuario atualizar(Usuario usuario) {
		em.getTransaction().begin();
		Usuario u = em.merge(usuario);
		em.getTransaction().commit();
		return u;

	}

	public Usuario atualizarSemMerge(Long id, String nome, String email) {
		em.getTransaction().begin();

		Usuario usuario = em.find(Usuario.class, id);
		if (usuario != null) {
			if (nome != null && !nome.trim().isEmpty()) {
				usuario.setNome(nome);
			}
			if (email != null && !email.trim().isEmpty()) {
				usuario.setEmail(email);
			}
		}

		em.getTransaction().commit();

		return usuario;
	}

	public void remove(Long id) {

		Usuario user = buscarPorID(id);

		if (user != null) {
			em.getTransaction().begin();
			em.remove(user);
			em.getTransaction().commit();
		}
	}

	public void fechar() {
		em.close();
	}

}
