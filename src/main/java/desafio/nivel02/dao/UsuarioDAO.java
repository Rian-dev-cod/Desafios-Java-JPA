package desafio.nivel02.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import desafio.nivel02.model.Usuario02;

public class UsuarioDAO {

	// 1️ Crie a classe DAO

	// 2️ Configure o EntityManagerFactory (static)

	// 3️ Crie o EntityManager

	// 4️ Crie um método para salvar o usuário

	// 5️ Crie um método:
//	     Usuario buscarPorEmail(String email)

	// 6️ Dentro do método buscarPorEmail:
//	     - Use JPQL (NÃO SQL)
//	     - Use o nome da CLASSE, não da tabela
//	     - Use parâmetro nomeado (:email)
//	     - Execute com getSingleResult
//	     - Trate o caso em que não existe resultado

	// 7️ Crie um método:
//	     List<Usuario> buscarPorNome(String nome)

	// 8️ Dentro do método buscarPorNome:
//	     - Use JPQL com LIKE
//	     - Use % antes e depois do nome
//	     - Use getResultList
//	     - Retorne lista vazia se não encontrar nada

	
	
	private static EntityManagerFactory emf;
	private EntityManager em;
	
	
	static {
		emf = Persistence.createEntityManagerFactory("desafio_jpa");
	}
	
	public UsuarioDAO() {
		em = emf.createEntityManager();
	}
	
	
	public void salvar (Usuario02 usuario) {
		em.getTransaction().begin();
		em.persist(usuario);
		em.getTransaction().commit();		
	}
	
	public List<Usuario02> buscaporNome(String nome) {
	    List<Usuario02> usuarios = em.createQuery(
	        "select u from Usuario02 u where u.nome like :nome",
	        Usuario02.class
	    )
	    .setParameter("nome", "%" + nome + "%")
	    .getResultList();

	    usuarios.forEach(u ->
	        System.out.println(u.getId() + " - " + u.getNome() + " | " + u.getEmail())
	    );

	    return usuarios;
	}
	
	public Usuario02 buscarPorID(Long id) {
		return em.find(Usuario02.class, id);
	}
	
	public List<Usuario02> getDominio(String nome) {
	    List<Usuario02> usuarios = em.createQuery(
	        "select u from Usuario02 u where u.nome like :nome",
	        Usuario02.class
	    )
	    .setParameter("nome", "%" + nome + "%")
	    .getResultList();

	    usuarios.forEach(u ->
	        System.out.println(u.getDominioEmail())
	    );

	    return usuarios;
	}
	
	public Usuario02 atualizarSemMerge(Long id, String nome, String email) {
		em.getTransaction().begin();

		Usuario02 usuario = em.find(Usuario02.class, id);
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

		Usuario02 user = buscarPorID(id);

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
