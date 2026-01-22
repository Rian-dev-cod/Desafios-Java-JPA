package desafio.nivel02.service;

import java.util.List;

import desafio.nivel02.dao.UsuarioDAO;
import desafio.nivel02.model.Usuario02;
import desafio.nivel02.repository.UsuarioRepository;

public class UsuarioService implements UsuarioRepository {

	// 1️ Crie a classe Service

	// 2️ Injete/crie o DAO

	// 3️ Crie método para cadastrar usuário
//	     - Valide nome
//	     - Valide email

	// 4️ Crie método para buscar usuário por email
//	     - Chame o DAO
//	     - Trate regra de negócio, se necessário

	// 5️ Crie método para buscar usuários por nome
//	     - Apenas delega ao DAO

	
	UsuarioDAO daoUsuario;

	public UsuarioService() {
		this.daoUsuario = new UsuarioDAO();
	}

	@Override
	public void cadastrarUsuario(String nome, String email) {

		if (nome == null && nome.isEmpty()) {
			throw new RuntimeException("Nome do usuario esta vazio!");
		}

		if (email == null && email.isEmpty()) {
			throw new RuntimeException("Email do usuario esta vazio!");
		}

		Usuario02 user = new Usuario02(nome, email);
		daoUsuario.salvar(user);
	}

	@Override
	public void atualizar(Long id, String nome, String email) {
		Usuario02 user = buscarPorID(id);

		if (user == null) {
			throw new RuntimeException("Usuario não encontrado");
		}

		if (nome == null && nome.isEmpty()) {
			throw new RuntimeException("Nome do usuario esta vazio!");
		}

		if (email == null && email.isEmpty()) {
			throw new RuntimeException("Email do usuario esta vazio!");
		}

		daoUsuario.atualizarSemMerge(id, nome, email);

	}

	@Override
	public List<Usuario02> listaPorNome(String nome) {
		return daoUsuario.buscaporNome(nome);
	}

	@Override
	public Usuario02 buscarPorID(Long id) {
		return daoUsuario.buscarPorID(id);
	}

	@Override
	public List<Usuario02> getDominioEmail(String nome) {
		return daoUsuario.getDominio(nome);
	}
	
	@Override
	public void excluir(Long id) {
		daoUsuario.remove(id);
	}

	@Override
	public void fechar() {

		daoUsuario.fechar();
	}

}
