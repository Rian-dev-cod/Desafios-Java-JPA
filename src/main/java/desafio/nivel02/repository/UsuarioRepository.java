package desafio.nivel02.repository;

import java.util.List;

import desafio.nivel02.model.Usuario02;

public interface UsuarioRepository {

	public void cadastrarUsuario(String nome, String email);
	
	public void atualizar(Long id, String nome, String email);
	
	public List<Usuario02> listaPorNome(String nome);
	
	public void excluir(Long id);
	
	public Usuario02 buscarPorID(Long id);
	
	public List<Usuario02> getDominioEmail(String nome);

	public void fechar();
	
}
