package com.felipe.repository.dao;

import java.util.List;

import com.felipe.model.MotivoOs;
import com.felipe.repository.MontivoOsRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class MotivoOsDAO implements MontivoOsRepository {


	@Inject
	private EntityManager entityManager;

	@Override
	public MotivoOs getPorCodigo(Integer id) {

		return entityManager.find(MotivoOs.class, id);
	}

	@Override
	public List<MotivoOs> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<MotivoOs> cq = cb.createQuery(MotivoOs.class);
		Root<MotivoOs> root = cq.from(MotivoOs.class);


		cq.select(root);

		List<MotivoOs> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public void salvar(MotivoOs c) {
		System.out.print("Criando");
		System.out.print(c.getDescricao());
		entityManager.merge(c);
	}

	@Override
	public void excluir(MotivoOs c) {
		MotivoOs motivoos = getPorCodigo(c.getId());
		entityManager.remove(motivoos);
	}

}
