package com.felipe.repository.dao;

import java.util.List;


import com.felipe.model.Cidade;
import com.felipe.repository.CidadeRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;



@ApplicationScoped
public class CidadeDAO implements CidadeRepository {

	@Inject
	private EntityManager entityManager;


	@Override
	public void salvar(Cidade cidade) {
		entityManager.persist(cidade);

	}

	@Override
	public List<Cidade> getTodos() {
		System.out.print("Select todos");
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Cidade> cq = cb.createQuery(Cidade.class);
		Root<Cidade> root = cq.from(Cidade.class);

		cq.select(root);
		List<Cidade> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public Cidade getPorCodigo(Integer id) {

		return entityManager.find(Cidade.class, id);
	}

	@Override
	public List<Cidade> getPorFiltro(String filtro, String descricao) {

		return null;
	}

}
