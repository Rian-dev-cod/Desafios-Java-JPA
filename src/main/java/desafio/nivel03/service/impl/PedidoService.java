package desafio.nivel03.service.impl;

import desafio.nivel03.dao.PedidoDAO;
import desafio.nivel03.service.PedidoRepository;

public class PedidoService implements PedidoRepository{

	PedidoDAO daoPedido;

	public PedidoService() {
		this.daoPedido = new PedidoDAO();
	}
	
	
	@Override
	public void criarPedido(double valor) {
		daoPedido.criarPedido(valor);
		
	}
	
}
