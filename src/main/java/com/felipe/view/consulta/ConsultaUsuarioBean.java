package com.felipe.view.consulta;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.felipe.model.PrivilegioUsuario;
import com.felipe.model.Usuario;
import com.felipe.repository.UsuarioRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;


@Named
@ViewScoped
public class ConsultaUsuarioBean  implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private UsuarioRepository usuarioDao;
	private ArrayList<Usuario> listUsuario = new ArrayList<Usuario>();
	private Integer tipoPequisa;
	private String descricao;
	private boolean showSelectMenu = false;
	private boolean showTextInput = false;
	private boolean render = false;

	public PrivilegioUsuario[] getPrivilegioUsuario() {
		return PrivilegioUsuario.values();
	}

	public void buscar() {

		listUsuario = (ArrayList<Usuario>) usuarioDao.getPorFiltro(tipoPequisa, descricao);

	}

	public void modificaPesquisaDescricao(ValueChangeEvent event) {
		Integer a = (Integer) event.getNewValue();

		switch (a) {
			case 3:
				this.showSelectMenu = true;
				this.showTextInput = false;
				this.render = true;
				break;
			case 0:
				this.showSelectMenu = false;
				this.showTextInput = false;
				this.render = false;
				break;
			default:
				this.showSelectMenu = false;
				this.showTextInput = true;
				this.render = true;
				break;
		}

	}

	public List<Usuario> getListUsuario() {
		return listUsuario;
	}

	public Integer getTipoPequisa() {
		return tipoPequisa;
	}

	public void setTipoPequisa(Integer tipoPequisa) {
		this.tipoPequisa = tipoPequisa;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public boolean isShowTextInput() {
		return showTextInput;
	}

	public boolean isShowSelectMenu() {
		return showSelectMenu;
	}

	public boolean isRender() {
		return render;
	}

}
