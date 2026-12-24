package com.felipe.repository.dao;

import java.util.List;

import com.felipe.model.Cliente;
import com.felipe.model.Dvr;
import com.felipe.model.StatusPortas;
import com.felipe.repository.DvrRepository;
import com.felipe.repository.StatusPortaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;


@ApplicationScoped
public class DvrDAO implements DvrRepository {


	@Inject
	private EntityManager entityManager;
	
	@Inject
	private StatusPortaRepository statusPortasDao;
	
	
	@Override
	public Dvr getPorCodigo(Integer id) {

		return entityManager.find(Dvr.class, id);
	}

	@Override
	public List<Dvr> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Dvr> cq = cb.createQuery(Dvr.class);
		Root<Dvr> root = cq.from(Dvr.class);

		cq.select(root);
		List<Dvr> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public void salvar(Dvr c) {

		entityManager.persist(c);
	}

	@Override
	public void excluir(Dvr c) {
		entityManager.remove(c);
	}

	@Override
	public List<Dvr> getTodosPorCliente(Cliente c) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Dvr> cq = cb.createQuery(Dvr.class);
		Root<Dvr> root = cq.from(Dvr.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("cliente").get("id"), c.getId());

		cq.select(root).where(serviceIsEqServiceCode);

		List<Dvr> results = entityManager.createQuery(cq).getResultList();
		return results;
		
	}

	@Override
	public List<Dvr> getTodosUltimaAtualizacao() {
		List<Dvr> listDvr = this.getTodos();
		for (Dvr dvr : listDvr) {

			StatusPortas status = statusPortasDao.getUltimoStatus(dvr);
			try {
				dvr.setUltimoStatus(status.isPortaHttp() && status.isPortaServico());
			} catch (Exception e) {
				dvr.setUltimoStatus(false);
			}

		}
		return listDvr;
	}

	@Override
	public List<Dvr> getporSerial(String serial) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Dvr> cq = cb.createQuery(Dvr.class);
		Root<Dvr> root = cq.from(Dvr.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("numeroSerie"), serial);

		cq.select(root).where(serviceIsEqServiceCode);

		List<Dvr> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

}
