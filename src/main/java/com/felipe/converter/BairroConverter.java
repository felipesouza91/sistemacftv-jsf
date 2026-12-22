package com.felipe.converter;




import com.felipe.model.Bairro;
import com.felipe.repository.BairroRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = Bairro.class)
public class BairroConverter implements Converter {

	private Repositorios repositorio = new Repositorios();

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		Bairro retorno = null;
		BairroRepository bairroDao = repositorio.getBairro();
		if (value != null) {
			retorno = bairroDao.getPorCodigo(Integer.parseInt(value));
		}
		return retorno;
	}

	@Override
	public String getAsString(FacesContext contexte, UIComponent componet, Object value) {
		if (value != null) {
			return ((Bairro) value).getId().toString();
		}
		return null;
	}

}
