package com.felipe.repository.dao;

import java.util.ArrayList;
import java.util.List;

import com.felipe.model.Cliente;
import com.felipe.model.Dvr;
import com.felipe.model.VerificacaoGravacao;
import com.felipe.repository.VerificacaoGravacaoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class VerificacaoGravacaoDAO implements VerificacaoGravacaoRepository {

	@Inject
	private EntityManager entityManager;	
	
	@Override
	public VerificacaoGravacao getPorCodigo(Integer id) {

		return entityManager.find(VerificacaoGravacao.class, id);
	}

	@Override
	public List<VerificacaoGravacao> getPorDvr(Dvr dvr) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<VerificacaoGravacao> cq = cb.createQuery(VerificacaoGravacao.class);
		Root<VerificacaoGravacao> root = cq.from(VerificacaoGravacao.class);
		
		cq.select(root).where(cb.equal(root.get("dvr").get("id"), dvr.getId()));

		List<VerificacaoGravacao> results = entityManager.createQuery(cq).getResultList();
		return results;
		
	}

	@Override
	public List<VerificacaoGravacao> getPorCliente(Cliente cliente) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<VerificacaoGravacao> cq = cb.createQuery(VerificacaoGravacao.class);
		Root<VerificacaoGravacao> root = cq.from(VerificacaoGravacao.class);
		
		cq.select(root).where(cb.equal(root.get("dvr").get("client").get("id"), cliente.getId()));

		List<VerificacaoGravacao> results = entityManager.createQuery(cq).getResultList();
		return results;

	}

	@Override
	public List<VerificacaoGravacao> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<VerificacaoGravacao> cq = cb.createQuery(VerificacaoGravacao.class);
		Root<VerificacaoGravacao> root = cq.from(VerificacaoGravacao.class);
		
		cq.select(root);

		List<VerificacaoGravacao> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public void salvar(VerificacaoGravacao obj) {
		entityManager.merge(obj);
	}

	@Override
	public VerificacaoGravacao getUltimoTeste(Dvr obj) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<VerificacaoGravacao> cq = cb.createQuery(VerificacaoGravacao.class);
		Root<VerificacaoGravacao> root = cq.from(VerificacaoGravacao.class);
		
		cq.select(root).where(cb.equal(root.get("dvr").get("id"), obj.getId())).orderBy(cb.desc(root.get("dataTeste")));

		VerificacaoGravacao results = entityManager.createQuery(cq).getSingleResult();
		return results;


	}

	@Override
	public List<VerificacaoGravacao> getPorFiltro(int codigoFiltro, String filtro) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<VerificacaoGravacao> cq = cb.createQuery(VerificacaoGravacao.class);
		Root<VerificacaoGravacao> root = cq.from(VerificacaoGravacao.class);
		List<Predicate> predicates = new ArrayList<Predicate>();
		switch (codigoFiltro) {
			// Retorna filtro equipamento
			case 1: {
				predicates.add(cb.like(root.get("dvr").get("modeloFabricante"), "%"+filtro+ "%"));
				break;
			}
		}
		cq.select(root).where(predicates);
		List<VerificacaoGravacao> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

}
