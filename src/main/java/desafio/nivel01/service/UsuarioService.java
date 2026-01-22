package desafio.nivel01.service;

import java.util.List;

import desafio.nivel01.dao.UsuarioDAO;
import desafio.nivel01.model.Usuario;
import desafio.nivel01.repository.UsuarioRepository;

public class UsuarioService implements UsuarioRepository {

	UsuarioDAO DAOusuario;

	public UsuarioService() {
	    this.DAOusuario = new UsuarioDAO();
	}
	
	@Override
	public void cadastraUsuario(String nome, String email) {
		if (nome == null || nome.isEmpty()) {
			throw new RuntimeException("Nome do Usuario é obrigatorio");
		}

		if (email == null || email.isEmpty()) {
			throw new RuntimeException("Email do Usuario é obrigatorio");
		}

		Usuario user = new Usuario(nome, email);

		DAOusuario.salvar(user);
	}

	@Override
	public Usuario buscarPorID(Long id) {
		return DAOusuario.buscarPorID(id);
	}

	@Override
	public List<Usuario> listarUsuario() {
		return DAOusuario.listaUsuario();
	}

	@Override
	public void atualizaUsuario(Long id, String nome, String email) {
		Usuario user = buscarPorID(id);
		if (user == null) {
			throw new RuntimeException("Usuario não encontrado");
		}

		user.setNome(nome);
		user.setEmail(email);
		DAOusuario.atualizar(user);

	}
	
	@Override
	public Usuario atualizarSemMerge(Long id, String nome, String email) {	
		Usuario user = buscarPorID(id);
		if (user == null) {
			throw new RuntimeException("Usuario não encontrado");
		}
		
		return DAOusuario.atualizarSemMerge(id, nome, email);
	}

	@Override
	public void remove(Long id) {
		DAOusuario.remove(id);
	}

	@Override
	public void fechar() {
		DAOusuario.fechar();
	}

}
