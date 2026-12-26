package com.felipe.converter;

import com.felipe.model.Dvr;
import com.felipe.repository.DvrRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

@FacesConverter(forClass = Dvr.class, managed = true)
public class DvrConverter implements Converter {
	
	@Inject
	DvrRepository dvrDao;

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		Dvr retorno = null;
		
		if (value != null && !value.equals("")) {
			try {
				retorno = dvrDao.getPorCodigo(Integer.parseInt(value));
			} catch (Exception e) {
				retorno = null;
			}
		}
		return retorno;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		if (value != null) {
			Integer id = ((Dvr) value).getId();
			return id == null ? null : id.toString();
		}
		return null;
	}

}
