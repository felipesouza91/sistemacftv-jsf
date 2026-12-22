package com.felipe.converter;



import com.felipe.model.VerificacaoGravacao;
import com.felipe.repository.VerificacaoGravacaoRepository;
import com.felipe.util.Repositorios;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(forClass = VerificacaoGravacao.class)
public class VerificacaoGravacaoConverter implements Converter {

	private Repositorios rep = new Repositorios();

	@Override
	public Object getAsObject(FacesContext context, UIComponent componet, String value) {

		VerificacaoGravacao retorno = null;
		VerificacaoGravacaoRepository gravacao = rep.getVerificacaoGravacao();
		if (value != null) {
			retorno = gravacao.getPorCodigo(new Integer(value));
		}
		return retorno;
	}

	@Override
	public String getAsString(FacesContext context, UIComponent componet, Object value) {

		if (value != null) {
			Integer id = ((VerificacaoGravacao) value).getId();
			return id == null ? null : id.toString();
		}
		return null;
	}

}
