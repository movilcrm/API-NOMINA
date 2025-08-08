package com.ApiNomina.Model.ticmov_invercolok;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name = "tblContableRetencion")
@IdClass(tblContableRetencionPK.class)
public class tblContableRetencion {
	
	@Id
	@Column(name= "idConcepto")
	private Integer idConcepto;
	
	@Id
	@Column(name= "idSubcuenta")
	private String idSubcuenta;
	
	@Id
	@Column(name= "idPersona")
	private Integer idPersona;
		
	
	@Column(name= "nombreConcepto")
	private String nombreConcepto;
	
	@Column(name= "porcentajeRetencion")
	private Double porcentajeRetencion;
	
	@Column(name= "vrBaseRetencion")
	private Double vrBaseRetencion;
	
	@Column(name= "estado")
	private Integer estado;
	
	@Column(name= "idSeq")
	private Integer idSeq;
	
	@Column(name= "idTipoOrdenAlcance")
	private Integer idTipoOrdenAlcance;

	public Integer getIdConcepto() {
		return idConcepto;
	}

	public void setIdConcepto(Integer idConcepto) {
		this.idConcepto = idConcepto;
	}

	public String getIdSubcuenta() {
		return idSubcuenta;
	}

	public void setIdSubcuenta(String idSubcuenta) {
		this.idSubcuenta = idSubcuenta;
	}

	public Integer getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Integer idPersona) {
		this.idPersona = idPersona;
	}

	public String getNombreConcepto() {
		return nombreConcepto;
	}

	public void setNombreConcepto(String nombreConcepto) {
		this.nombreConcepto = nombreConcepto;
	}

	public Double getPorcentajeRetencion() {
		return porcentajeRetencion;
	}

	public void setPorcentajeRetencion(Double porcentajeRetencion) {
		this.porcentajeRetencion = porcentajeRetencion;
	}

	public Double getVrBaseRetencion() {
		return vrBaseRetencion;
	}

	public void setVrBaseRetencion(Double vrBaseRetencion) {
		this.vrBaseRetencion = vrBaseRetencion;
	}

	public Integer getEstado() {
		return estado;
	}

	public void setEstado(Integer estado) {
		this.estado = estado;
	}

	public Integer getIdSeq() {
		return idSeq;
	}

	public void setIdSeq(Integer idSeq) {
		this.idSeq = idSeq;
	}

	public Integer getIdTipoOrdenAlcance() {
		return idTipoOrdenAlcance;
	}

	public void setIdTipoOrdenAlcance(Integer idTipoOrdenAlcance) {
		this.idTipoOrdenAlcance = idTipoOrdenAlcance;
	}
	
	

}
