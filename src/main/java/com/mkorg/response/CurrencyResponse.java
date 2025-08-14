package com.mkorg.response;

import lombok.Data;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@Data
public class CurrencyResponse {
	private  Integer currencyId;
	private String currencyFrom;
	private String currencyTo;
	private Double currencyValue;
	

}
