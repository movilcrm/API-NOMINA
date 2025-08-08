package com.ApiNomina.Model.ticmov_invercolok;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;


@Entity
@Table(name = "tblDctos")
@IdClass(TblDctosTicmov_invercolokPK.class)
public class TblDctosTicmov_invercolok {
	
	@Id
	@Column(name= "idlocal")
	private Integer IDLOCAL;
	
	@Id
	@Column(name= "idtipoorden")
	private Integer IDTIPOORDEN;
	
	@Id
	@Column(name= "IDORDEN")
	private Integer IDORDEN;
	
	@Id
	@Column(name= "iddcto")
	private Integer idDcto;
	
	@Id
	@Column(name= "indicador")
	private Integer indicador;
	
	
	@Column(name= "idcliente")
	private String idCliente;
	
	@Column(name= "fechadcto")
	private Timestamp fechaDcto;
	
	@Column(name= "idEstado")
	private Integer idEstado;
	
	@Column(name= "IDUSUARIO")
	private Integer IDUSUARIO;
	
	@Column(name= "fechaDctoNitCC")
	private String fechaDctoNitCC;
	
	@Column(name= "idPeriodo")
	private Integer idPeriodo;
	
	@Column(name= "vrbase")
	private Double vrbase;
	
	@Column(name= "vriva")
	private Double vriva;
	
	@Column(name= "idtiponegocio")
	private Integer idtiponegocio;
	
	@Column(name= "vrrtefuente")
	private Double vrrtefuente;
	
	@Column(name= "vrdescuento")
	private Double vrdescuento;
	
	@Column(name= "vrrteiva")
	private Double vrrteiva;
	
	@Column(name= "vrrteica")
	private Double vrrteica;
	
	@Column(name= "vrcostomv")
	private Double vrcostomv;
	
	@Column(name= "vrcostoind")
	private Double vrcostoind;
	
	@Column(name= "nombretercero")
	private String nombretercero;
	
	@Column(name= "vrimpoconsumo")
	private Double vrimpoconsumo;
	
	@Column(name= "iddctocruce")
	private Integer iddctocruce;
	
	@Column(name= "idlocalcruce")
	private Integer idlocalcruce;
	
	@Column(name= "idtipoordencruce")
	private Integer idtipoordencruce;
	
	@Column(name= "idordencruce")
	private Integer idordencruce;
	
	@Column(name= "iddctonitcc")
	private String iddctonitcc;
	
	@Column(name= "fechadctonitcc")
	private String fechadctonitcc;
	
	@Column(name= "cufe")
	private String cufe;
	
	
	
	
	

	public Double getVrbase() {
		return vrbase;
	}

	public void setVrbase(Double vrbase) {
		this.vrbase = vrbase;
	}

	public Double getVriva() {
		return vriva;
	}

	public void setVriva(Double vriva) {
		this.vriva = vriva;
	}

	public Integer getIdtiponegocio() {
		return idtiponegocio;
	}

	public void setIdtiponegocio(Integer idtiponegocio) {
		this.idtiponegocio = idtiponegocio;
	}

	public Double getVrrtefuente() {
		return vrrtefuente;
	}

	public void setVrrtefuente(Double vrrtefuente) {
		this.vrrtefuente = vrrtefuente;
	}

	public Double getVrdescuento() {
		return vrdescuento;
	}

	public void setVrdescuento(Double vrdescuento) {
		this.vrdescuento = vrdescuento;
	}

	public Double getVrrteiva() {
		return vrrteiva;
	}

	public void setVrrteiva(Double vrrteiva) {
		this.vrrteiva = vrrteiva;
	}

	public Double getVrrteica() {
		return vrrteica;
	}

	public void setVrrteica(Double vrrteica) {
		this.vrrteica = vrrteica;
	}

	public Double getVrcostomv() {
		return vrcostomv;
	}

	public void setVrcostomv(Double vrcostomv) {
		this.vrcostomv = vrcostomv;
	}

	public Double getVrcostoind() {
		return vrcostoind;
	}

	public void setVrcostoind(Double vrcostoind) {
		this.vrcostoind = vrcostoind;
	}

	public String getNombretercero() {
		return nombretercero;
	}

	public void setNombretercero(String nombretercero) {
		this.nombretercero = nombretercero;
	}

	public Double getVrimpoconsumo() {
		return vrimpoconsumo;
	}

	public void setVrimpoconsumo(Double vrimpoconsumo) {
		this.vrimpoconsumo = vrimpoconsumo;
	}

	public Integer getIddctocruce() {
		return iddctocruce;
	}

	public void setIddctocruce(Integer iddctocruce) {
		this.iddctocruce = iddctocruce;
	}

	public Integer getIdlocalcruce() {
		return idlocalcruce;
	}

	public void setIdlocalcruce(Integer idlocalcruce) {
		this.idlocalcruce = idlocalcruce;
	}

	public Integer getIdtipoordencruce() {
		return idtipoordencruce;
	}

	public void setIdtipoordencruce(Integer idtipoordencruce) {
		this.idtipoordencruce = idtipoordencruce;
	}

	public Integer getIdordencruce() {
		return idordencruce;
	}

	public void setIdordencruce(Integer idordencruce) {
		this.idordencruce = idordencruce;
	}

	public String getIddctonitcc() {
		return iddctonitcc;
	}

	public void setIddctonitcc(String iddctonitcc) {
		this.iddctonitcc = iddctonitcc;
	}

	public String getFechadctonitcc() {
		return fechadctonitcc;
	}

	public void setFechadctonitcc(String fechadctonitcc) {
		this.fechadctonitcc = fechadctonitcc;
	}

	public String getCufe() {
		return cufe;
	}

	public void setCufe(String cufe) {
		this.cufe = cufe;
	}

	public Integer getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Integer idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getFechaDctoNitCC() {
		return fechaDctoNitCC;
	}

	public void setFechaDctoNitCC(String fechaDctoNitCC) {
		this.fechaDctoNitCC = fechaDctoNitCC;
	}

	public Integer getIDUSUARIO() {
		return IDUSUARIO;
	}

	public void setIDUSUARIO(Integer iDUSUARIO) {
		IDUSUARIO = iDUSUARIO;
	}

	public Timestamp getFechaDcto() {
		return fechaDcto;
	}

	public void setFechaDcto(Timestamp fechaDcto) {
		this.fechaDcto = fechaDcto;
	}

	public Integer getIDLOCAL() {
		return IDLOCAL;
	}

	public void setIDLOCAL(Integer iDLOCAL) {
		IDLOCAL = iDLOCAL;
	}

	public Integer getIDTIPOORDEN() {
		return IDTIPOORDEN;
	}

	public void setIDTIPOORDEN(Integer iDTIPOORDEN) {
		IDTIPOORDEN = iDTIPOORDEN;
	}

	public Integer getIDORDEN() {
		return IDORDEN;
	}

	public void setIDORDEN(Integer iDORDEN) {
		IDORDEN = iDORDEN;
	}

	public Integer getIdDcto() {
		return idDcto;
	}

	public void setIdDcto(Integer idDcto) {
		this.idDcto = idDcto;
	}

	public Integer getIndicador() {
		return indicador;
	}

	public void setIndicador(Integer indicador) {
		this.indicador = indicador;
	}

	public String getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}

	public Integer getIdEstado() {
		return idEstado;
	}

	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}

}
