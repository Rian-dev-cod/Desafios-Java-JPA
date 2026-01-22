package desafio.nivel01.repository;

import java.util.List;

import desafio.nivel01.model.Usuario;

public interface UsuarioRepository {

	
	public void cadastraUsuario(String nome, String email);
	
	public Usuario buscarPorID(Long id);
	
	public List<Usuario> listarUsuario();
	
	public void atualizaUsuario(Long id ,String nome, String email);
	
	public Usuario atualizarSemMerge(Long id, String nome, String email);
	
	public void remove(Long id);
	
	public void fechar();
	
}
