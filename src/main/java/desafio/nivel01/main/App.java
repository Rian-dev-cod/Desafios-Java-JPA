package desafio.nivel01.main;

import desafio.nivel01.service.UsuarioService;

public class App {

	public static void main(String[] args) {

		
		// 1️ Marque a classe como entidade JPA

		// 2️ Crie o atributo id do tipo Long

		// 3️ Marque o id como chave primária

		// 4️ Configure a geração automática do id

		// 5️ Crie o atributo nome (String)

		// 6️ Crie o atributo email (String)

		// 7️ Crie um construtor vazio (obrigatório para JPA)

		// 8️ Crie um construtor com nome e email

		// 9️ Gere getters e setters

		// 10 Busque o Usuario pelo ID usando find
		// ⚠️ Neste momento o objeto está MANAGED

		// ⚠️ Altere nome e email diretamente no objeto

		// ⚠️ NÃO use merge aqui

		// ⚠️ Faça commit

		
		UsuarioService user = new UsuarioService();

		String nome = "Rian Atualizado";

		String email = "riancosta816@gmail.com";

		
		

		System.out.println(user.listarUsuario());
		


//		usuario.setNome("Rian Arruda Costa");

	}

}
