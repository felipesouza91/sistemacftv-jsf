package com.felipe.util;


import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.jpa.HibernatePersistenceConfiguration;
import org.hibernate.tool.schema.Action;

import com.felipe.model.Atendimento;
import com.felipe.model.Bairro;
import com.felipe.model.Cidade;
import com.felipe.model.Cliente;
import com.felipe.model.Contato;
import com.felipe.model.Dvr;
import com.felipe.model.FechamentoOs;
import com.felipe.model.Modelo;
import com.felipe.model.MotivoOs;
import com.felipe.model.OrdemServico;
import com.felipe.model.Porta;
import com.felipe.model.StatusPortas;
import com.felipe.model.Usuario;
import com.felipe.model.VerificacaoGravacao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

@ApplicationScoped
public class HibernateUtil {

	private static SessionFactory sessionFactory;
	private static Session currentSession;
	private static EntityManager entityManager;

	private HibernateUtil() {
	}

	@Produces
	public static EntityManager createEntityManager() {
		if (entityManager == null) {
			String dataBaseUser = System.getenv("DATABASE_USER") != null ? System.getenv("DATABASE_USER") : "root";
			String dataBasePassword = System.getenv("DATABASE_PASSWORD") != null ? System.getenv("DATABASE_PASSWORD") : "1234";
			String databaseUrl = System.getenv("DATABASE_URL") != null ? System.getenv("DATABASE_URL") : "jdbc:postgresql://localhost:5432/sistema_cftv";
			PersistenceConfiguration cfg = new HibernatePersistenceConfiguration("CFTV-PU")
					.jdbcUrl(databaseUrl)
					.jdbcUsername(dataBaseUser)
					.jdbcPassword(dataBasePassword)
					.managedClass(Atendimento.class)
					.managedClass(Bairro.class)
					.managedClass(Cidade.class)
					.managedClass(Cliente.class)
					.managedClass(Contato.class)
					.managedClass(Dvr.class)
					.managedClass(FechamentoOs.class)
					.managedClass(Modelo.class)
					.managedClass(MotivoOs.class)
					.managedClass(OrdemServico.class)
					.managedClass(Porta.class)
					.managedClass(StatusPortas.class)
					.managedClass(Usuario.class)
					.managedClass(VerificacaoGravacao.class)
					.showSql(true, true, false)
					.schemaToolingAction(Action.NONE);

			EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory(cfg);
			entityManager = entityManagerFactory.createEntityManager();
			return entityManager;
		}
		return entityManager;
	}

	public static Session getSession() {
		if (currentSession == null || !currentSession.isOpen()) {
			Session session = createEntityManager().unwrap(Session.class);
			sessionFactory = session.getSessionFactory();
			try {
				return sessionFactory.getCurrentSession();
			} catch (HibernateException e) {
				currentSession = sessionFactory.openSession();
				return currentSession;
			}
		}
		return currentSession;

	}
}
