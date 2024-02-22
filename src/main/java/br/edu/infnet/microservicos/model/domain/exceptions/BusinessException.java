package br.edu.infnet.microservicos.model.domain.exceptions;

import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
public class BusinessException extends Exception {
	public ArrayList<BusinessValidation> errors = new ArrayList<BusinessValidation>();


	public BusinessException() {

	}
	public BusinessException(BusinessValidation validation) {
		this.errors.add(validation);
	}

	public void AddError(BusinessValidation validation) {
		this.errors.add(validation);
	}
	public void ValidateAndThrow() throws BusinessException {
		if (errors.stream().count() > 0)
			throw this;
	}
}

@Getter
@Setter
public class BusinessValidation {
	public String errorName = "Erros de validação";
	public String erroDescription;
}