package desafio.nivel03.main;

import desafio.nivel03.service.impl.PedidoService;
import desafio.nivel03.service.impl.Usuario03Service;

public class App {

	public static void main(String[] args) {

		
		Usuario03Service user = new Usuario03Service();
		
		PedidoService pedido = new PedidoService();
		

		user.addPedido(3L, 2L);
		
	}

}
