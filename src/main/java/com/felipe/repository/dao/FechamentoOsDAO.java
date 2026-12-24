package com.felipe.repository.dao;

import java.util.Collection;
import java.util.List;

import com.felipe.model.Cliente;
import com.felipe.model.FechamentoOs;
import com.felipe.model.OrdemServico;
import com.felipe.repository.FechamentoOsRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;


@ApplicationScoped
public class FechamentoOsDAO implements FechamentoOsRepository {


	@Inject
	private EntityManager entityManager;

	@Override
	public FechamentoOs getPorCodigo(Integer id) {

		return entityManager.find(FechamentoOs.class, id);
	}

	@Override
	public List<FechamentoOs> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<FechamentoOs> cq = cb.createQuery(FechamentoOs.class);
		Root<FechamentoOs> root = cq.from(FechamentoOs.class);

		cq.select(root);
		List<FechamentoOs> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public void salvar(FechamentoOs fechamento) {

		entityManager.persist(fechamento);
	}

	@Override
	public void excluir(FechamentoOs fechamento) {

		entityManager.remove(fechamento);
	}

	@Override
	public FechamentoOs getPorOrdemDeServico(OrdemServico os) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<FechamentoOs> cq = cb.createQuery(FechamentoOs.class);
		Root<FechamentoOs> root = cq.from(FechamentoOs.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("os").get("id"), os.getId());

		cq.select(root).where(serviceIsEqServiceCode);

		FechamentoOs results = entityManager.createQuery(cq).getSingleResult();
		return results;
		
	}

	@Override
	public Collection<FechamentoOs> getPorCliente(Cliente cliente) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<FechamentoOs> cq = cb.createQuery(FechamentoOs.class);
		Root<FechamentoOs> root = cq.from(FechamentoOs.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("os").get("cliente").get("id"), cliente.getId());

		cq.select(root).where(serviceIsEqServiceCode);

		List<FechamentoOs> results = entityManager.createQuery(cq).getResultList();
		return results;
		
	}

}
