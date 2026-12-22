package com.felipe.converter;



import com.felipe.model.MotivoOs;
import com.felipe.repository.MontivoOsRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = MotivoOs.class)
public class MotivoOsConverter implements Converter {
	private Repositorios repositorio = new Repositorios();

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {
		MotivoOs retorno = null;
		MontivoOsRepository motivoOsDao = repositorio.getMotivoOss();
		if (value != null && !value.equals("")) {
			retorno = motivoOsDao.getPorCodigo(new Integer(value));
		}

		return retorno;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {
		if (value != null) {
			Integer id = ((MotivoOs) value).getId();
			return id == null ? null : id.toString();
		}
		return null;
	}

}
