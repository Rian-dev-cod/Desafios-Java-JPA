package desafio.nivel05.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {

	private static EntityManagerFactory emf = 
			Persistence.createEntityManagerFactory("desafio_jpa");
	
	
	public static EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	
}
