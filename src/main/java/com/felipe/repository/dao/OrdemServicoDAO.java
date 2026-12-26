package com.felipe.repository.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

import com.felipe.model.Cliente;
import com.felipe.model.MotivoOs;
import com.felipe.model.OrdemServico;
import com.felipe.repository.OrdemServicoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;



@ApplicationScoped
public class OrdemServicoDAO implements OrdemServicoRepository {

	@Inject
	private EntityManager entityManager;


	@Override
	public OrdemServico getPorCodigo(Integer id) {
		return entityManager.find(OrdemServico.class, id);
	}

	@Override
	public List<OrdemServico> getPorCodigoService(Integer codigoService) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		Predicate serviceIsEqServiceCode = cb.equal(root.get(OrdemServico.CODIGO_SERVICE_COLUMN), codigoService);

		cq.select(root).where(serviceIsEqServiceCode);

		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public List<OrdemServico> getTodos() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		cq.select(root);
		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public void salvar(OrdemServico c) {
		entityManager.persist(c);
	}

	@Override
	public void excluir(OrdemServico c) {
		OrdemServico os = this.getPorCodigo(c.getId());
		if ( os.getFechamento() != null) {			
			entityManager.remove(os.getFechamento());
		}
		entityManager.remove(os);
	}

	@Override
	public List<OrdemServico> getPorFiltro(int codigoFiltro, String descricao) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);
		List<Predicate> predicates = new ArrayList<Predicate>();
		switch (codigoFiltro) {

			case 1: {
				predicates.add(cb.like(root.get("cliente").get("razaoSocial"), "%"+descricao+ "%"));
				break;
			}
			case 2: {
				predicates.add(cb.like(root.get("cliente").get("fantazia"), "%"+descricao+ "%"));
				break;
			}
			case 3: {
				predicates.add(cb.like(root.get("cliente").get("bairro").get("nome"), "%"+descricao+ "%"));
				break;
			}
			case 4: {
				predicates.add(cb.like(root.get("cliente").get("rua"), "%"+descricao+ "%"));
				break;
			}
			case 6: {
				predicates.add(cb.equal(root.get("prioridadeOs"),descricao));
				break;
			}
			case 8: {
				predicates.add(cb.equal(root.get("codigoService"),descricao));
				break;
			}
			default: {
				break;
			}
		}

		cq.select(root).where(predicates);
		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public List<OrdemServico> getTodosPorCliente(Cliente c) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		
		Predicate client = cb.equal(root.get("cliente").get("id"), c.getId());

		cq.select(root).where(client);

		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
		

	}

	@Override
	public List<OrdemServico> getPorFiltroData(int tipoPequisa, Date dataPesquisa) {
		Date dataPesquisafinal = new Date();
		dataPesquisafinal.setTime(dataPesquisa.getTime());
		dataPesquisafinal.setHours(23);
		dataPesquisafinal.setMinutes(59);
		dataPesquisafinal.setSeconds(59);
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		
		Predicate client = cb.between(root.get("dataAbertura"), dataPesquisa, dataPesquisafinal);

		cq.select(root).where(client);

		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;


	}

	@Override
	public List<OrdemServico> getPorMotivoOs(MotivoOs motivoOs) {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		
		Predicate client = cb.equal(root.get("motivoOs").get("id"), motivoOs.getId());

		cq.select(root).where(client);

		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
	
	}

	@Override
	public List<OrdemServico> getSemService() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		
		Predicate client = cb.isNull(root.get("codigoService").get("id"));

		cq.select(root).where(client);

		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public List<OrdemServico> getSemFechamento() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		
		Predicate client = cb.isNull(root.get("fechamento").get("id"));

		cq.select(root).where(client);

		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

	@Override
	public List<OrdemServico> getComPendencias() {
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<OrdemServico> cq = cb.createQuery(OrdemServico.class);
		Root<OrdemServico> root = cq.from(OrdemServico.class);

		Predicate fechamentoIsNull = cb.isNull(root.get("fechamento"));
		Predicate prioridadeMatches = cb.equal(root.get("prioridadeOs"), "PRIORIDADE");
		Predicate serviceIsNull = cb.isNull(root.get(OrdemServico.CODIGO_SERVICE_COLUMN));

		Predicate serviceOrPrioridade = cb.or(serviceIsNull, prioridadeMatches);
		cq.select(root).where(cb.and(serviceOrPrioridade, fechamentoIsNull));

		List<OrdemServico> results = entityManager.createQuery(cq).getResultList();
		return results;
	}

}
