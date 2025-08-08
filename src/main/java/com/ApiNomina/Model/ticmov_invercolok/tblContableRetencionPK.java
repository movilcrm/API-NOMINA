package com.ApiNomina.Model.ticmov_invercolok;

import java.io.Serializable;

public class tblContableRetencionPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer idConcepto;
	
	
	private String idSubcuenta;
	private Integer idPersona;

	
	
	public tblContableRetencionPK() {
		super();
	}
	public tblContableRetencionPK(Integer idConcepto,  String idSubcuenta, Integer idPersona) {
		super();
		this.idConcepto = idConcepto;
		this.idSubcuenta = idSubcuenta;
		this.idPersona = idPersona;

	}
	public Integer getIdConcepto() {
		return idConcepto;
	}

	public String getIdSubcuenta() {
		return idSubcuenta;
	}
	
	public Integer getIdPersona() {
		return idPersona;
	}
	
	
	public void setIdConcepto(Integer idConcepto) {
		this.idConcepto = idConcepto;
	}

	public void setIDTIPOORDEN(String idSubcuenta) {
		this.idSubcuenta = idSubcuenta;
	}
	
	public void setIdPersona(Integer idPersona) {
		this.idPersona = idPersona;
	}


}
