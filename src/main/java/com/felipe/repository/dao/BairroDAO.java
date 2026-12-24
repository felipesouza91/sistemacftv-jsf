package com.felipe.repository.dao;

import java.util.List;

import com.felipe.model.Bairro;
import com.felipe.model.Cidade;
import com.felipe.repository.BairroRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;



@ApplicationScoped
public class BairroDAO implements BairroRepository {

	@Inject
	private EntityManager entityManager;
	
	public BairroDAO() {}


	@Override
	public void salvar(Bairro bairro) {
		entityManager.persist(bairro);

	}

	@Override
	public List<Bairro> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Bairro> cq = cb.createQuery(Bairro.class);
		Root<Bairro> root = cq.from(Bairro.class);

		cq.select(root);
		List<Bairro> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public Bairro getPorCodigo(Integer id) {
		return entityManager.find(Bairro.class, id);
	}

	@Override
	public List<Bairro> getPorFiltro(String filtro, String descricao) {
		return null;
	}

	@Override
	public List<Bairro> getPorCidade(Cidade cidade) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Bairro> cq = cb.createQuery(Bairro.class);
		Root<Bairro> root = cq.from(Bairro.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("cidade").get("id"), cidade.getId());

		cq.select(root).where(serviceIsEqServiceCode);

		List<Bairro> results = entityManager.createQuery(cq).getResultList();
		return results;
	
	}

}
