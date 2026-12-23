package com.felipe.converter;



import com.felipe.model.FechamentoOs;
import com.felipe.repository.FechamentoOsRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.inject.Inject;

@jakarta.faces.convert.FacesConverter(forClass = FechamentoOs.class)
public class FechamentoOsConverter implements Converter {
	
	
	@Inject
	FechamentoOsRepository fechamentoDao;

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		
		FechamentoOs retorno = null;
		if (value != null && !value.equals("")) {
			retorno = fechamentoDao.getPorCodigo(Integer.parseInt(value));

		}
		return retorno;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		if (value != null) {
			Integer id = ((FechamentoOs) value).getId();
			return id == null ? "" : id.toString();
		}
		return null;
	}

}
