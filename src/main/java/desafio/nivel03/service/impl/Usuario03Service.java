package desafio.nivel03.service.impl;

import desafio.nivel03.dao.PedidoDAO;
import desafio.nivel03.dao.Usuario03DAO;
import desafio.nivel03.model.Pedido;
import desafio.nivel03.model.Usuario03;
import desafio.nivel03.service.Usuario03Repository;

public class Usuario03Service implements Usuario03Repository{

	Usuario03DAO daoUser;
	PedidoDAO daopedido;
	
	public Usuario03Service() {
		this.daoUser = new Usuario03DAO();
		this.daopedido = new PedidoDAO();
	}
	
	
	
	@Override
	public void cadastrarUsuarioP(String nome, String email, double valor) {
		daoUser.criarUsuarioPedido(nome, email, valor);
	}
	
	@Override
	public void addPedido(Long idUsuario, Long idPedido) {

		Usuario03 user = daoUser.buscaPorID(idUsuario);
		if (user == null) {
			throw new RuntimeException("Usuario não encontrado!");
		}
		

		Pedido pedido = daopedido.pedidoID(idPedido);
		if (pedido == null) {
			throw new RuntimeException("Usuario não encontrado!");
		}
		

		pedido.setUsuario(user);;
		user.addPedido(pedido);
		
		daoUser.atualizarUsuario(user);
		
	}
	
	@Override
	public void salvaUsuario(String nome, String email) {
		
		Usuario03 user = new Usuario03(nome, email);
		daoUser.atualizarUsuario(user);
		
	}
	
	
}
