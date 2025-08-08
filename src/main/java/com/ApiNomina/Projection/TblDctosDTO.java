package com.ApiNomina.Projection;

import java.sql.Timestamp;

public interface TblDctosDTO {
	
	Integer getIDLOCAL();
	Integer getIdTipoOrden();
	Integer getIdDcto();
	Integer getIdOrden();
	String getFechaDcto();
	Double getIndicador();
	String getIdCliente();
	Double getVrBase();
	Double getVrIva();
	Double getVrCostoMV();
	String getNombreTercero();
	String getIdDctoNitCC();
	Timestamp getFechaDctoNitCC();
	Integer getIdLocalCruce();
	Integer getIdTipoOrdenCruce();
	Integer getIdDctoCruce();
	Double getVrImpoconsumo();
	Double getVrFactura();
	String getFechaVcto();
	
	Double getVrDescuento();
	Double getVrRteFuente();
	Integer getIdDctoStr();
	String getNombreTipoNegocio();
	Integer getIdTipoNegocio();
	String getAliasUsuario();
	String getNombreRuta();
	String getNombreEstrato();
	String getOBSERVACION();
	String getCC_Nit();
	
	Double getVrSaldo();
	Double getVrAbono();
	String getFechaAbono();
	String getNumeroMedidor();
	
	Double getVrVentaUnitario();
	
	String getObservacion();
	
	String getDireccionTercero();
	Integer getOrdenRuta();
	Double getVrPago();
	Integer getIdRuta();
	
	Double getIdVendedor();
	
	String getCufe();
	String getQr();
	
	Double getVrRteIca();
	Double getVrRteIva();
	
	Double getVrDsctoFcro();
	
	Integer getDiasMora();
	Integer getIdPlu();
	String getNombrePlu();
	
	String getNombreVendedor();
	String getFechaTx();
	
	Integer getIDUSUARIO();
	String getNombreUsuario();
	Integer getIdPeriodo();
	
	String getFechaConRecargo();
	String getTelefonoFijo();
	String getEmail();
	Integer getIdCiudad();
	Integer getDiasPlazo();
	Double getVrTipoNegativo();
	Double getVrBaseUnitarioSinIva();
	Double getVrVentaUnitarioSinIva();
	String getNombreTipoNegativo();
	void setJson(String json);
	
	Double getVrSubsidio();
	Integer getIdTipoNegativo();
	Double getCantidad();
	Double getPORCENTAJEIVA();
	Double getVrIvaUnitario();
	Double getPorcentajeRteFuente();
	Integer getTaxId_RteFuente();
	Double getPorcentajeRteIva();
	Integer getTaxId_RteIva();
	Integer getTaxId_Iva();
	Double getVrUnitarioRteFuente();
	Double getVrUnitarioRteIva();
	
	String getPrefijo();
	Integer getSignoConcepto();
	
	Double getPorcentajeIva();
	String getOrdencompra();
	String getStrIdReferencia();
	Integer getIdcopia();
	String getNombreCopia();
	Double getVrventaoriginal();
	Double getPorcentajeDscto();
	Double getVrventaconiva();
	Double getVrVentaConIvaSinDscto();
	Double getVrVentaSinIva();
	String getNombreCategoria();
	String getNombreMarca();
	Double getVrcosto();
	Double getVrcostoind();
	Double getVrcostoindsiniva();
	Double getVrcostoconiva();
	Double getVrcostosiniva();
	Double getVrventasindscto();
	Double getVrivaventa();
	Double getVrcostonegociado();
	Double getVrcostonegociadoconiva();
	Double getVrcostonegociadosiniva();
	
	Integer getIdordencruce();
	Integer getIdlocaldestino();
	Integer getIdremision();
	String getNombrecajero();
    String getNombrecausa();
    Double getVrrtecree();
    
    Integer getIdCategoria();
    Integer getIdApiNE();
    Integer getId();
    Double getVrSalarioBasico();
    String getFechaInicioContrato();
    String getFechaPagoInicio();
    String getFechaPagoFin();
    Integer getDiasContrato();
    Integer getIdMedio();
    String getEntidadMedio();
    String getCuentaMedio();
    Integer getIdPluNE();
    Double getVrDevengado();
    Double getVrDeduccion();
    
    Double getVRVENTAUNITARIO();

}
