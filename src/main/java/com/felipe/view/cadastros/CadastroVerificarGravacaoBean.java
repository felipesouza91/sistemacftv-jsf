package com.felipe.view.cadastros;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;


import com.felipe.model.Cliente;
import com.felipe.model.Dvr;
import com.felipe.model.VerificacaoGravacao;
import com.felipe.repository.DvrRepository;
import com.felipe.repository.VerificacaoGravacaoRepository;
import com.felipe.util.FacesUtil;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;

@Named
@ViewScoped
public class CadastroVerificarGravacaoBean implements Serializable {

	private static final long serialVersionUID = 1L;

	
	@Inject
	private VerificacaoGravacaoRepository testeDao;
	
	@Inject
	private DvrRepository dvrRepository;

	private VerificacaoGravacao teste = new VerificacaoGravacao(Calendar.getInstance().getTime());

	private Cliente cliente;

	private ArrayList<Dvr> listDvr = new ArrayList<Dvr>();

	public void salvar() {
		try {
			teste.setUsuario(((HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest())
					.getUserPrincipal().getName());
			testeDao.salvar(teste);
			FacesUtil.addMensagem(FacesMessage.SEVERITY_INFO, "Testes salvo com sucesso");
		} catch (Exception e) {
			FacesUtil.addMensagem(FacesMessage.SEVERITY_ERROR, "Erro ao salvar teste");
		}

	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public void setTeste(VerificacaoGravacao teste) {
		this.teste = teste;
	}

	public VerificacaoGravacao getTeste() {
		return teste;
	}


	public List<Dvr> getListDvr() {
		if (cliente != null) {
			listDvr.addAll(dvrRepository.getTodosPorCliente(this.cliente));
		} else {
			return Collections.emptyList();
		}
		return listDvr;

	}

}