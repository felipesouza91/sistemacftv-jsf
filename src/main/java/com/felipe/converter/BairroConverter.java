package com.felipe.converter;




import com.felipe.model.Bairro;
import com.felipe.repository.BairroRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

@FacesConverter(forClass = Bairro.class, managed = true)
public class BairroConverter implements Converter {

	@Inject
	BairroRepository bairroDao;

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		Bairro retorno = null;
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
