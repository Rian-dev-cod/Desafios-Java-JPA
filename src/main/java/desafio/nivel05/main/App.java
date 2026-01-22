package desafio.nivel05.main;

import java.util.List;

import desafio.nivel05.dto.Usuario05ResponseDTO;
import desafio.nivel05.dto.Usuario05ResumoDTO;
import desafio.nivel05.service.Usuario05Service;

public class App {
	
	public static void main(String[] args) {
		
		Usuario05Service user = new Usuario05Service();
		Usuario05ResumoDTO user01 = new Usuario05ResumoDTO();
		
//		user01.setNome("Jessica");
		//		user01.setEmail("jessica@gmail.com");
		
		//		user.criarUsuario(user01);
		System.out.println(user.buscarPorID(1L));
	
		List<Usuario05ResponseDTO> list = user.listPagina(0, 2);

	    System.out.println("\nLista de usuários:");
	    list.forEach(System.out::println);
		
	}

}
