package desafio.nivel04.main;

import desafio.nivel04.model.Pedido04;
import desafio.nivel04.model.Usuario04;
import desafio.nivel04.service.PedidoService;
import desafio.nivel04.service.UsuarioService;

public class App {

	public static void main(String[] args) {
		
		UsuarioService userService = new UsuarioService();
		
		Usuario04 user = new Usuario04("Rian", "riancosta816@gamil.com");
		
		PedidoService pedidoS = new PedidoService();
		
		Pedido04 pedido = new Pedido04(8456);
		
		pedidoS.criarPedido(pedido);
		
		userService.cadastrarUsuario(user);
		
	}
	
}
