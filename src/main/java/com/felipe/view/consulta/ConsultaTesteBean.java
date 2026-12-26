package com.felipe.view.consulta;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.felipe.model.Dvr;
import com.felipe.model.VerificacaoGravacao;
import com.felipe.repository.DvrRepository;
import com.felipe.repository.VerificacaoGravacaoRepository;
import com.felipe.util.Repositorios;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class ConsultaTesteBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private  DvrRepository dvrDao;

	@Inject
	private  VerificacaoGravacaoRepository testeDao;


	private ArrayList<Dvr> listDvr = new ArrayList<Dvr>();

	private ArrayList<VerificacaoGravacao> listTeste = new ArrayList<VerificacaoGravacao>();

	@PostConstruct
	public void init() {
		listDvr.addAll(dvrDao.getTodos());

		for (Dvr dvr : listDvr) {
			VerificacaoGravacao testando = testeDao.getUltimoTeste(dvr);
			if (testando == null) {
				listTeste.add(new VerificacaoGravacao(dvr));
			} else {
				listTeste.add(testando);
			}

		}
	}

	public List<VerificacaoGravacao> getListTeste() {
		return listTeste;
	}

}
