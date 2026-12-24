package com.felipe.repository.dao;

import java.util.ArrayList;
import java.util.List;

import com.felipe.model.Cliente;
import com.felipe.repository.ClienteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;



@ApplicationScoped
public class ClienteDAO implements ClienteRepository {

	@Inject
	private EntityManager entityManager;	


	@Override
	public Cliente getPorCodigo(Integer id) {

		return entityManager.find(Cliente.class, id);
	}

	@Override
	public List<Cliente> getPorCodigoService(Integer codigoService) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);
		Root<Cliente> root = cq.from(Cliente.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get("codigoService"), codigoService);

		cq.select(root).where(serviceIsEqServiceCode);

		List<Cliente> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public List<Cliente> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);
		Root<Cliente> root = cq.from(Cliente.class);


		cq.select(root);

		List<Cliente> results = entityManager.createQuery(cq).getResultList();
		return results;

	}

	@Override
	public void salvar(Cliente c) {
		entityManager.persist(c);
	}

	@Override
	public void excluir(Cliente c) {
		entityManager.remove(c);

	}

	@Override
	public List<Cliente> getPorFiltro(int codigoFiltro, String descricao) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);
		Root<Cliente> root = cq.from(Cliente.class);
		List<Predicate> predicates = new ArrayList<Predicate>();
		
		switch (codigoFiltro) {

			case 1: {
				predicates.add(cb.like(root.get("dominio"), "%"+descricao+ "%"));
				break;

			}
			case 2: {
				predicates.add(cb.like(root.get("razaoSocial"), "%"+descricao+ "%"));
				break;
				
			}
			case 3: {
				predicates.add(cb.like(root.get("fantazia"), "%"+descricao+ "%"));
				break;

			}
			case 4: {
				predicates.add(cb.like(root.get("bairro").get("nome"), "%"+descricao+ "%"));
				break;
			
			}
			case 5: {
				predicates.add(cb.like(root.get("rua"), "%"+descricao+ "%"));
			
			}
			case 6: {
				predicates.add(cb.equal(root.get("codigoService"),descricao));
				break;
			}

		}
		cq.select(root).where(predicates);
		List<Cliente> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

}
