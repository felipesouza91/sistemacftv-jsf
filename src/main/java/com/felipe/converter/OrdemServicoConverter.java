package com.felipe.converter;


import com.felipe.model.OrdemServico;
import com.felipe.repository.OrdemServicoRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = OrdemServico.class)
public class OrdemServicoConverter implements Converter {

	Repositorios repositorios = new Repositorios();

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		OrdemServico retorno = null;
		OrdemServicoRepository osDao = repositorios.getOs();
		if (value != null) {
			retorno = osDao.getPorCodigo(new Integer(value));
		}
		return retorno;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		String id = null;
		if (value != null && !value.equals("null")) {
			try {
				id = ((OrdemServico) value).getId().toString();
			} catch (Exception e) {
				id = null;
			}
		}
		return id;
	}

}
