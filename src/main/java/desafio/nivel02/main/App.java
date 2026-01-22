package desafio.nivel02.main;

import desafio.nivel02.service.UsuarioService;

public class App {

	
	public static void main(String[] args) {
		
		
		// 1️ No atributo nome:
//	     - Não pode ser nulo
//	     - Tamanho máximo: 100

	// 2️ No atributo email:
//	     - Não pode ser nulo
//	     - Deve ser único
//	     - Tamanho máximo: 150

	// 3️ Crie um atributo:
//	     private String dominioEmail;
	//
	// 4️ Marque esse atributo para NÃO ser persistido no banco

	// 5️ Crie um método que:
//	     - Extraia o domínio do email
//	     - Exemplo: "teste@gmail.com" → "gmail.com"

		
		UsuarioService user = new UsuarioService();
		
		
		
		System.out.println(user.listaPorNome(""));
		
	}
	
}
