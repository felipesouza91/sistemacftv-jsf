package com.felipe.repository.dao;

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
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;



@ApplicationScoped
public class OrdemServicoDAO implements OrdemServicoRepository {

	@Inject
	private EntityManager entityManager;

	private static final String CLIENTE_TABLE_NAME = "cliente";

	
	public OrdemServicoDAO() {}

	@Override
	public OrdemServico getPorCodigo(Integer id) {

		return (OrdemServico) session.createCriteria(OrdemServico.class).add(Restrictions.eq("id", id)).uniqueResult();
	}

	@Override
	public List<OrdemServico> getPorCodigoService(Integer codigoService) {

		return session.createCriteria(OrdemServico.class).add(Restrictions.eq(OrdemServico.CODIGO_SERVICE_COLUMN, codigoService)).list();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrdemServico> getTodos() {

		return session.createCriteria(OrdemServico.class).list();
	}

	@Override
	public void salvar(OrdemServico c) {

		session.merge(c);

	}

	@Override
	public void excluir(OrdemServico c) {

		session.delete(c);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrdemServico> getPorFiltro(int codigoFiltro, String descricao) {

		switch (codigoFiltro) {

			case 0: {
				return session.createCriteria(OrdemServico.class).list();

			}
			case 1: {
				return session.createCriteria(OrdemServico.class).createAlias(CLIENTE_TABLE_NAME, "c")
						.add(Restrictions.ilike("c.razaoSocial", descricao, MatchMode.ANYWHERE)).list();
			}
			case 2: {
				return session.createCriteria(OrdemServico.class).createAlias(CLIENTE_TABLE_NAME, "c")
						.add(Restrictions.ilike("c.fantazia", descricao, MatchMode.ANYWHERE)).list();
			}
			case 3: {
				return session.createCriteria(OrdemServico.class).createAlias(CLIENTE_TABLE_NAME, "c")
						.add(Restrictions.ilike("c.bairro.nome", descricao, MatchMode.ANYWHERE)).list();
			}
			case 4: {
				return session.createCriteria(OrdemServico.class).createAlias(CLIENTE_TABLE_NAME, "c")
						.add(Restrictions.ilike("c.rua", descricao, MatchMode.ANYWHERE)).list();
			}
			case 6: {
				return session.createCriteria(OrdemServico.class).add(Restrictions.eq("prioridadeOs", descricao)).list();

			}
			case 8: {
				return this.getPorCodigoService(Integer.parseInt(descricao));
			}

			default: {
				return null;
			}

		}

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrdemServico> getTodosPorCliente(Cliente c) {

		return session.createCriteria(OrdemServico.class).createAlias(CLIENTE_TABLE_NAME, "c")
				.add(Restrictions.eq("c.id", c.getId())).list();

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrdemServico> getPorFiltroData(int tipoPequisa, Date dataPesquisa) {
		Date dataPesquisafinal = new Date();
		dataPesquisafinal.setTime(dataPesquisa.getTime());
		dataPesquisafinal.setHours(23);
		dataPesquisafinal.setMinutes(59);
		dataPesquisafinal.setSeconds(59);
		return session.createCriteria(OrdemServico.class).add(Restrictions.gt("dataAbertura", dataPesquisa))
				.add(Restrictions.lt("dataAbertura", dataPesquisafinal)).list();

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrdemServico> getPorMotivoOs(MotivoOs motivoOs) {

		return session.createCriteria(OrdemServico.class).createAlias("motivoOs", "mOs")
				.add(Restrictions.eq("mOs.id", motivoOs.getId())).list();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrdemServico> getSemService() {

		return session.createCriteria(OrdemServico.class).add(Restrictions.isNull(OrdemServico.CODIGO_SERVICE_COLUMN)).list();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrdemServico> getSemFechamento() {

		return session.createCriteria(OrdemServico.class).add(Restrictions.isNull("fechamento")).list();
	}

	@SuppressWarnings("unchecked")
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
		System.out.print(results.size());
		return results;
	}

}
