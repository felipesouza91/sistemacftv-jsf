package com.felipe.util;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import org.hibernate.Session;
import org.hibernate.Transaction;

@WebFilter(servletNames = { "facesServlet" })
public class HibernateSessionFilter implements Filter {
	

	private static final Logger logger = Logger.getLogger(HibernateSessionFilter.class.getName());

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		
		Session session = HibernateUtil.getSession();
		Transaction trx = null;

		try {
			trx = session.beginTransaction();
			request.setAttribute("session", session);

			chain.doFilter(request, response);

			trx.commit();
		} catch (Exception e) {
			logger.log(Level.WARNING, e.getMessage(), e);;
			if (trx != null) {
				trx.rollback();
			}
		} finally {
			session.close();
		}

	}

	@Override
	public void init(FilterConfig arg0) throws ServletException {

	}

	@Override
	public void destroy() {
	}
}
