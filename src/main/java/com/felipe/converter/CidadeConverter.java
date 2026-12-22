package com.felipe.converter;



import com.felipe.model.Cidade;
import com.felipe.repository.CidadeRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = Cidade.class)
public class CidadeConverter implements Converter {
	private Repositorios repositorios = new Repositorios();
	private CidadeRepository cidadeDao = repositorios.getCidade();

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		Cidade retorno = null;
		if (value != null) {
			retorno = cidadeDao.getPorCodigo(Integer.parseInt(value));
			return retorno;
		}
		return retorno;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		if (value != null) {
			return ((Cidade) value).getId().toString();
		}
		return null;
	}

}
