package com.felipe.view.cadastros;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.felipe.model.Bairro;
import com.felipe.model.Cidade;
import com.felipe.model.Cliente;
import com.felipe.model.Dvr;
import com.felipe.model.OrdemServico;
import com.felipe.repository.BairroRepository;
import com.felipe.repository.CidadeRepository;
import com.felipe.repository.ClienteRepository;
import com.felipe.repository.OrdemServicoRepository;
import com.felipe.util.FacesUtil;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;


@Named
@ViewScoped
public class CadastroClienteBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private ClienteRepository clienteDao;
	
	@Inject
	private CidadeRepository cidadeRepository;
	
	@Inject
	private BairroRepository bairroRepository;
	
	@Inject
	private OrdemServicoRepository ordemDao ;
	

	
	private Cidade cidade;
	private Cliente cliente = new Cliente();
	private ArrayList<Bairro> listBairro = new ArrayList<Bairro>();
	private List<Dvr> listDvr = new ArrayList<Dvr>();
	private List<Cidade> listCidade = new ArrayList<Cidade>();
	private List<OrdemServico> listOrdens = new ArrayList<OrdemServico>();
	private OrdemServico osExcluir;


	@PostConstruct
	public void init() {
		listCidade.addAll(cidadeRepository.getTodos());
		preencheBairro();
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		if (cliente == null) {
			this.cliente = new Cliente();
			listBairro.clear();
			preencheBairro();
		} else {
			
			this.cliente = cliente;
			this.listBairro.add(this.cliente.getBairro());
			cidade = this.cliente.getBairro().getCidade();
			this.listDvr.addAll(
					cliente.getListDvr().stream()
					.filter(item -> !listDvr.stream()
									.anyMatch(dvr -> dvr.getId().equals(item.getId())
											)
									)
					.toList()
					);
			listarOrdens();
		}

	}

	public List<Bairro> getListBairro() {
		return listBairro;
	}

	public void preencheBairro() {
		
		if (cidade != null) {
			listBairro = (ArrayList<Bairro>) bairroRepository.getPorCidade(cidade);
		} else {
			listBairro = (ArrayList<Bairro>) bairroRepository.getTodos();
		}

	}

	public void salvarCliente() {
		clienteDao.salvar(this.cliente);
		FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Cadastrado com sucesso!");
	}
	
	public void excluir() {
		try {
			ordemDao.excluir(osExcluir);
			FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Ordem de Serviço excluida com sucesso");
			listOrdens = ordemDao.getTodosPorCliente(cliente);
		} catch (Exception e) {
			FacesUtil.addMensagem(FacesMessage.SEVERITY_ERROR, "Erro ao excluir ordem");
		}
	}

	public List<Dvr> getListDvr() {
		if (cliente == null) {
			return listDvr;
		} else {
			listDvr = (List<Dvr>) this.cliente.getListDvr();
			return listDvr;
		}
	}

	public List<Cidade> getListCidade() {
		return listCidade;
	}

	public List<OrdemServico> getListOrdens() {
		return listOrdens;
	}

	public Cidade getCidade() {
		return cidade;
	}

	public void setCidade(Cidade cidade) {
		this.cidade = cidade;
	}

	public void novoCliente() {
		this.cliente = new Cliente();
	}

	public void listarOrdens() {
		if (cliente != null) {
			listOrdens = ordemDao.getTodosPorCliente(cliente);
		}
	}
	
	public void setOsExcluir(OrdemServico osExcluir) {
		this.osExcluir = osExcluir;
	}
}
