package com.felipe.model;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;

import org.hibernate.annotations.Type;

@Entity
public class FechamentoOs implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@SequenceGenerator(allocationSize = 1)
	private Integer id;

	@Column(nullable = false)
	private String motivoFechamento;

	@Column(nullable = false)
	private Date dataFechamento;

	@Column(nullable = false)
	private Date dataVisita;

	@Column(nullable = false)
	private String tecnico;

	private String observcaoServico;

	@OneToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	@JoinColumn(name = "os", referencedColumnName = "id", nullable = false, unique = true)
	private OrdemServico os;

	public FechamentoOs() {

	}

	public FechamentoOs(Date dataFechamento) {
		this.dataFechamento = dataFechamento;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMotivoFechamento() {
		return motivoFechamento;
	}

	public void setMotivoFechamento(String motivoFechamento) {
		this.motivoFechamento = motivoFechamento;
	}

	public Date getDataFechamento() {
		return dataFechamento;
	}

	public void setDataFechamento(Date dataFechamento) {
		this.dataFechamento = dataFechamento;
	}

	public Date getDataVisita() {
		return dataVisita;
	}

	public void setDataVisita(Date dataVisita) {
		this.dataVisita = dataVisita;
	}

	public String getTecnico() {
		return tecnico;
	}

	public void setTecnico(String tecnico) {
		this.tecnico = tecnico;
	}

	public OrdemServico getOs() {
		return os;
	}

	public void setOs(OrdemServico os) {
		this.os = os;
	}

	public String getObservcaoServico() {
		return observcaoServico;
	}

	public void setObservcaoServico(String observcaoServico) {
		this.observcaoServico = observcaoServico;
	}

}
