package com.felipe.repository.dao;

import java.util.Date;
import java.util.List;

import com.felipe.model.Cliente;
import com.felipe.model.Dvr;
import com.felipe.model.StatusPortas;
import com.felipe.repository.StatusPortaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;



@ApplicationScoped
public class StatusPortaDAO implements StatusPortaRepository {

	@Inject
	private EntityManager entityManager;	

	@Override
	public StatusPortas getPorCodigo(Integer id) {

		return entityManager.find(StatusPortas.class, id);
	}

	@Override
	public List<StatusPortas> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<StatusPortas> cq = cb.createQuery(StatusPortas.class);
		Root<StatusPortas> root = cq.from(StatusPortas.class);



		cq.select(root);

		List<StatusPortas> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public void salvar(StatusPortas c) {

		entityManager.merge(c);

	}

	@Override
	public void excluir(StatusPortas c) {

		entityManager.remove(c);

	}

	@Override
	public List<StatusPortas> getTodosPorCliente(Cliente c) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<StatusPortas> cq = cb.createQuery(StatusPortas.class);
		Root<StatusPortas> root = cq.from(StatusPortas.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("dvr").get("cliente").get("id"), c.getId());

		cq.select(root).where(serviceIsEqServiceCode);

		List<StatusPortas> results = entityManager.createQuery(cq).getResultList();
		return results;

	}

	@Override
	public List<StatusPortas> getPorFiltroData(int tipoPequisa, Date dataPesquisa) {

		return null;
	}

	@Override
	public StatusPortas getUltimoStatus(Dvr c) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<StatusPortas> cq = cb.createQuery(StatusPortas.class);
		Root<StatusPortas> root = cq.from(StatusPortas.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("dvr").get("id"), c.getId());
		cq.select(root).where(serviceIsEqServiceCode).orderBy(cb.asc(root.get("dataTeste")));

		StatusPortas results = entityManager.createQuery(cq).getSingleResultOrNull();
		return results;
		
	}

	@Override
	public List<StatusPortas> getTodosDvr(Dvr dvr) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<StatusPortas> cq = cb.createQuery(StatusPortas.class);
		Root<StatusPortas> root = cq.from(StatusPortas.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("dvr").get("id"), dvr.getId());
		cq.select(root).where(serviceIsEqServiceCode);

		List<StatusPortas> results = entityManager.createQuery(cq).getResultList();
		return results;
		

	}

}
