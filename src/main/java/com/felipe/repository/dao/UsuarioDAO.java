package com.felipe.repository.dao;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.felipe.model.Usuario;
import com.felipe.repository.UsuarioRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class UsuarioDAO implements UsuarioRepository, Serializable {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private EntityManager entityManager;	


	@Override
	public Usuario getPorCodigo(Integer id) {

		return entityManager.find(Usuario.class, id);
	}

	@Override
	public List<Usuario> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
		Root<Usuario> root = cq.from(Usuario.class);

		cq.select(root);

		List<Usuario> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public void salvar(Usuario c) {
		entityManager.persist(c);

	}

	@Override
	public void excluir(Usuario c) {

		entityManager.remove(c);
	}

	@Override
	public List<Usuario> getPorFiltro(Integer tipoPesquisa, String descricaoFiltro) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
		Root<Usuario> root = cq.from(Usuario.class);
		List<Predicate> predicates = new ArrayList<Predicate>();
		switch (tipoPesquisa) {

			case 1: {
				predicates.add(cb.like(root.get("nomeUsuario"), "%"+descricaoFiltro+ "%"));
				break;
			}
			case 2: {
				predicates.add(cb.like(root.get("nome"), "%"+descricaoFiltro+ "%"));
				break;
			
			}
			case 3: {
				predicates.add(cb.like(root.get("privilegio"), "%"+descricaoFiltro+ "%"));
				break;
			}

		}
		cq.select(root).where(predicates);
		List<Usuario> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public Usuario buscaLogin(String nome, String senha) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
		Root<Usuario> root = cq.from(Usuario.class);
		
		cq.select(root).where(cb.and(cb.equal(root.get("nomeUsuario"), nome), cb.equal(root.get("senha"), nome)));
		Usuario results = entityManager.createQuery(cq).getSingleResult();
		return results;
		
	}

}
