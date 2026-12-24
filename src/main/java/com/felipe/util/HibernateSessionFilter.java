package com.felipe.util;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceUnit;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import org.hibernate.Session;
import org.hibernate.Transaction;

@WebFilter(servletNames = { "facesServlet" })
public class HibernateSessionFilter implements Filter {
	
	@Inject
	private  EntityManager entityManager;

	

	private static final Logger logger = Logger.getLogger(HibernateSessionFilter.class.getName());

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		EntityTransaction trx = null;

		try {
			trx = entityManager.getTransaction();
			trx.begin();
			chain.doFilter(request, response);
			trx.commit();
		} catch (Exception e) {
			logger.log(Level.WARNING, e.getMessage(), e);;
			if (trx != null) {
				trx.rollback();
			}
		}

	}

	@Override
	public void init(FilterConfig arg0) throws ServletException {

	}

	@Override
	public void destroy() {
	}
}
