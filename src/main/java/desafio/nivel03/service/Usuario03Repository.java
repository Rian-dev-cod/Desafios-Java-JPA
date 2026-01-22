package desafio.nivel03.service;

public interface Usuario03Repository {

	// 1️ Crie método para cadastrar usuário com pedidos

	// 2️ Crie pedidos e associe ao usuário

	// 3️ Use o método adicionarPedido do Usuario

	// 4️ Salve apenas o Usuario

	public void cadastrarUsuarioP (String nome, String email, double valor);
	
	public void addPedido(Long idUsuario, Long idPedido);
	
	public void salvaUsuario(String nome, String email);
	
	
	
	
}
