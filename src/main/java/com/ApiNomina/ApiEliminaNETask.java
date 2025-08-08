package com.ApiNomina;

import java.text.DecimalFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Projection.TblLocalesDTO;
import com.ApiNomina.Service.dbaquamovil.TblDctosServiceDbaquamovil;
import com.ApiNomina.Service.dbaquamovil.TblLocalesServiceDbaquamovil;
import com.ApiNomina.Service.ticmov_invercolok.TblContableRetencionService;
import com.ApiNomina.Service.ticmov_invercolok.TblDctosServiceTicmov_invercolok;
import com.ApiNomina.Service.ticmov_invercolok.TblLocalesServiceTicmov_invercolok;
import com.ApiNomina.Service.wp_ami.TblDctosServiceWp_ami;
import com.ApiNomina.Service.wp_ami.TblLocalesServiceWp_ami;

@Component
public class ApiEliminaNETask  implements Runnable{
	
	Thread hilo;
    //
    private Integer idLocal;
    private Integer idTipoOrden;
    private Integer indicador;
    private Integer idDcto;
    private String json;
    private String resolucion;
    private String prefijo;
    private String sistema;
    private String nombreLocal;
    private String direccionLocal;
    private String telefonoLocal;
    private String ciudadLocal;
    private String emailLocal;
    private Integer idApiFinancia;
	
    

	

	@Autowired
    TblContableRetencionService tblContableRetencionService;
    
    @Autowired
    TblDctosServiceDbaquamovil tblDctosServiceDbaquamovil;
    
    @Autowired
    TblDctosServiceTicmov_invercolok tblDctosServiceTicmov_invercolok;
    
    @Autowired
    TblDctosServiceWp_ami tblDctosServiceWp_ami;
    
    @Autowired
    TblLocalesServiceDbaquamovil tblLocalesServiceDbaquamovil;
    
    @Autowired
    TblLocalesServiceTicmov_invercolok tblLocalesServiceTicmov_invercolok;
    
    @Autowired
    TblLocalesServiceWp_ami tblLocalesServiceWp_ami;
    
    
    @Override
    public void run() {

        System.out.println("ApiNETask iniciando.");

        //
        int xBandera = 0;
        int xTipoTrabajador = 1000;
        int xPeriodoNomina = 1001;
        int xTipoContrato = 1002;
        int xSubTipoTrabajador = 1003;
        Integer xCategoriaDevengado = 1400;
        int xCategoriaDeduccion = 1800;
        //
        int xIdMedioPagoEfectivo = 1;
        int xIdMedioPagoBanco = 2;
        boolean xLayoffsOk = false;
        
        
        Integer type_document_id = 10;

        //
        List<TblDctosDTO> listaDctoArr = null;        
        List<TblLocalesDTO> InfoLocal = null; //fachadaLocalBean
        
      //REDIRECCION BASE DE DATOS 
			 switch (getSistema().toLowerCase()) {
	         case "marketing":	  	        	 
	        	 System.out.println("Ingresò a marketing");
	        	 listaDctoArr = tblDctosServiceDbaquamovil.listaDctoNomina(idLocal, idTipoOrden, idDcto);
	        	 InfoLocal = tblLocalesServiceDbaquamovil.listaLocalFCH(idLocal);
	        	 
	             break;
	         case "webcomercial":	  	        	 	        	 
	        	 System.out.println("Ingresò a webcomercial");
	        	 listaDctoArr = tblDctosServiceTicmov_invercolok.listaDctoNomina(idLocal, idTipoOrden, idDcto);
	        	 InfoLocal = tblLocalesServiceTicmov_invercolok.listaLocalFCH(idLocal);
	        	 
	             break;
	         case "webpos":  	        	 	   
	        	 System.out.println("Ingresò a webpos");	        	 
	        	 listaDctoArr = tblDctosServiceWp_ami.listaDctoNomina(idLocal, idTipoOrden, idDcto);
	        	 InfoLocal = tblLocalesServiceWp_ami.listaLocalFCH(idLocal);
	            
	             break;
	         default:
	             System.err.println("Sistema desconocido: " + getSistema());
	           }
			 
			 System.out.println("listaDctoArr es : " + listaDctoArr);
			 

			    Integer Id = 0;
			    Integer PinSw = 0;
			    String razonSocial = "";
			    String direccion = "";
			    String telefono = "";
			    String email = "";
			    String nitNE = "";
			 
			 for (TblLocalesDTO local : InfoLocal) {
				 
				 Id = local.getId();
				 PinSw = local.getPinSw();
				 razonSocial = local.getRazonSocial();
				 direccion = local.getDireccion();
				 telefono = local.getTelefono();
				 email = local.getEmail();
				 nitNE = local.getNitNE();
				 
			 }
			 
			 
	

        //
		org.json.JSONObject objDcto = new org.json.JSONObject();

        try {

            //
            org.json.JSONObject objEnvironment = new org.json.JSONObject();
            org.json.JSONObject objXml_sequence_number = new org.json.JSONObject();
            org.json.JSONObject objGeneral_information = new org.json.JSONObject();

            org.json.JSONArray arrText = new org.json.JSONArray();
            org.json.JSONObject objText = new org.json.JSONObject();

            org.json.JSONObject objEmployer = new org.json.JSONObject();
            org.json.JSONObject objEmployee = new org.json.JSONObject();
            org.json.JSONObject objPeriod = new org.json.JSONObject();
            org.json.JSONObject objPayment = new org.json.JSONObject();

            //
            org.json.JSONArray arrPayment_dates = new org.json.JSONArray();
            org.json.JSONObject objPayment_dates = new org.json.JSONObject();

            org.json.JSONObject objAccrued = new org.json.JSONObject();
            org.json.JSONObject objEarn_basic = new org.json.JSONObject();
            org.json.JSONObject objTransports = new org.json.JSONObject();
            org.json.JSONArray arrTransports = new org.json.JSONArray();

            org.json.JSONObject objPrimas = new org.json.JSONObject();

            org.json.JSONObject objHoraExtraDiurna25 = new org.json.JSONObject();
            org.json.JSONObject objHoraExtraNocturna75 = new org.json.JSONObject();
            org.json.JSONObject objHoraRecargoNocturna35 = new org.json.JSONObject();
            org.json.JSONObject objSunday_and_holiday_daily_overtime = new org.json.JSONObject();
            org.json.JSONObject objDaily_surcharge_hours_on_sundays_and_holidays = new org.json.JSONObject();
            org.json.JSONObject objSunday_night_overtime_and_holidays = new org.json.JSONObject();
            org.json.JSONObject objSunday_and_holidays_night_surcharge_hours = new org.json.JSONObject();
            org.json.JSONObject objVacation = new org.json.JSONObject();
            org.json.JSONObject objLayoffs = new org.json.JSONObject();
            org.json.JSONObject objIncapacities = new org.json.JSONObject();
            org.json.JSONObject objLicensings = new org.json.JSONObject();
            org.json.JSONObject objBonuses = new org.json.JSONObject();
            org.json.JSONObject objAssistances = new org.json.JSONObject();
            org.json.JSONObject objLegal_strikes = new org.json.JSONObject();
            org.json.JSONObject objOther_concepts = new org.json.JSONObject();
            org.json.JSONObject objCompensations = new org.json.JSONObject();
            org.json.JSONObject objVouchers = new org.json.JSONObject();
            org.json.JSONObject objCommissions = new org.json.JSONObject();
            org.json.JSONObject objThird_party_payments = new org.json.JSONObject();
            org.json.JSONObject objAdvances = new org.json.JSONObject();
            org.json.JSONObject objEndowment = new org.json.JSONObject();
            org.json.JSONObject objSustainment_support = new org.json.JSONObject();
            org.json.JSONObject objTelecommuting = new org.json.JSONObject();
            org.json.JSONObject objCompany_withdrawal_bonus = new org.json.JSONObject();
            org.json.JSONObject objCompensation = new org.json.JSONObject();
            org.json.JSONObject objRefund = new org.json.JSONObject();

            org.json.JSONArray arrHoraExtraDiurna25 = new org.json.JSONArray();
            org.json.JSONArray arrHoraExtraNocturna75 = new org.json.JSONArray();
            org.json.JSONArray arrHoraRecargoNocturna35 = new org.json.JSONArray();
            org.json.JSONArray arrSunday_and_holiday_daily_overtime = new org.json.JSONArray();
            org.json.JSONArray arrDaily_surcharge_hours_on_sundays_and_holidays = new org.json.JSONArray();
            org.json.JSONArray arrSunday_night_overtime_and_holidays = new org.json.JSONArray();
            org.json.JSONArray arrSunday_and_holidays_night_surcharge_hours = new org.json.JSONArray();
            org.json.JSONArray arrVacation = new org.json.JSONArray();
            org.json.JSONArray arrLayoffs = new org.json.JSONArray();
            org.json.JSONArray arrIncapacities = new org.json.JSONArray();
            org.json.JSONArray arrLicensings = new org.json.JSONArray();
            org.json.JSONArray arrBonuses = new org.json.JSONArray();
            org.json.JSONArray arrAssistances = new org.json.JSONArray();
            org.json.JSONArray arrLegal_strikes = new org.json.JSONArray();
            org.json.JSONArray arrOther_concepts = new org.json.JSONArray();
            org.json.JSONArray arrCompensations = new org.json.JSONArray();
            org.json.JSONArray arrVouchers = new org.json.JSONArray();
            org.json.JSONArray arrCommissions = new org.json.JSONArray();
            org.json.JSONArray arrThird_party_payments = new org.json.JSONArray();
            org.json.JSONArray arrAdvances = new org.json.JSONArray();
            org.json.JSONArray arrEndowment = new org.json.JSONArray();
            org.json.JSONArray arrSustainment_support = new org.json.JSONArray();
            org.json.JSONArray arrTelecommuting = new org.json.JSONArray();
            org.json.JSONArray arrCompany_withdrawal_bonus = new org.json.JSONArray();
            org.json.JSONArray arrCompensation = new org.json.JSONArray();
            org.json.JSONArray arrRefund = new org.json.JSONArray();

            //--
            org.json.JSONObject objDeduction = new org.json.JSONObject();
            org.json.JSONObject objHealth = new org.json.JSONObject();
            org.json.JSONObject objPension_fund = new org.json.JSONObject();
            org.json.JSONObject objPension_security_fund = new org.json.JSONObject();
            org.json.JSONObject objOther_deductions = new org.json.JSONObject();
            org.json.JSONObject objTax_lien = new org.json.JSONObject();
            org.json.JSONObject objVoluntary_pension = new org.json.JSONObject();

            org.json.JSONArray arrOther_deductions = new org.json.JSONArray();

            //
            
            double totalDeducciones = 0.0;
            double totalDevengado = 0.0;
            
            
            DecimalFormat Sf2 = new DecimalFormat("############.00");

        
            xBandera = 1;
            for (int i = 0; i < listaDctoArr.size(); i++) {
            	
            	System.out.println("PROCESANDO IDPLU " + listaDctoArr.get(i).getIdPlu());
            	
            	
            	//
                objDcto.put("type_document_id", type_document_id);
                objDcto.put("establishment_name", razonSocial);
                objDcto.put("establishment_address", direccion);
                objDcto.put("establishment_phone", (telefono != null && telefono.matches("\\d+")) ? telefono : "11111111");
                objDcto.put("establishment_municipality", Id);
                objDcto.put("establishment_email", email);
                objDcto.put("head_note", "PRUEBA DE TEXTO LIBRE QUE DEBE POSICIONARSE EN EL ENCABEZADO DE PAGINA DE LA REPRESENTACION GRAFICA DE LA FACTURA ELECTRONICA VALIDACION PREVIA DIAN");
                objDcto.put("foot_note", "PRUEBA DE TEXTO LIBRE QUE DEBE POSICIONARSE EN EL PIE DE PAGINA DE LA REPRESENTACION GRAFICA DE LA FACTURA ELECTRONICA VALIDACION PREVIA DIAN");
                objDcto.put("type_note", 2);
                
                

                //period                
                String fechaInicioContrato = listaDctoArr.get(i).getFechaInicioContrato();
                String fechaInicioContratoCorta =  fechaInicioContrato.substring(0, 4) + "-" + fechaInicioContrato.substring(5, 7) + "-" + fechaInicioContrato.substring(8, 10);

                String fechaPagoInicio = listaDctoArr.get(i).getFechaPagoInicio();
                String fechaPagoInicioCorta =  fechaPagoInicio.substring(0, 4) + "-" + fechaPagoInicio.substring(5, 7) + "-" + fechaPagoInicio.substring(8, 10);
                
                String fechaPagoFin = listaDctoArr.get(i).getFechaPagoFin();
                String fechaPagoFinCorta =  fechaPagoFin.substring(0, 4) + "-" + fechaPagoFin.substring(5, 7) + "-" + fechaPagoFin.substring(8, 10);
                
                String fechaDcto = listaDctoArr.get(i).getFechaDcto();
            	String fechaDctoCorta =  fechaDcto.substring(0, 4) + "-" + fechaDcto.substring(5, 7) + "-" + fechaDcto.substring(8, 10);
                
                //                    
                objPeriod.put("admision_date", fechaInicioContratoCorta);
                objPeriod.put("settlement_start_date", fechaPagoInicioCorta);
                objPeriod.put("settlement_end_date", fechaPagoFinCorta);
                objPeriod.put("worked_time", "785.00");
                objPeriod.put("issue_date", fechaDctoCorta);
                
                // Se setea al json principal                              
                objDcto.put("period", objPeriod);
                
                
                //predecessor
                org.json.JSONObject objPredecessor = new org.json.JSONObject();
                
                objPredecessor.put("predecessor_number", idDcto);
                objPredecessor.put("predecessor_cune", listaDctoArr.get(i).getCufe());
                objPredecessor.put("predecessor_issue_date", fechaDctoCorta);
                
                // Se setea al json principal                              
                objDcto.put("predecessor", objPredecessor);
                
                
                //
                objDcto.put("prefix", "NE");
                objDcto.put("consecutive", idDcto + 10000); //Se le suma 10.000 al consegutivo de eliminacion
                objDcto.put("payroll_period_id", 5);
                objDcto.put("notes", "ENVIO DE NOMINA DE AJUSTE ELECTRONICA - ELIMINAR");

                xBandera = 2;


            }


            System.out.println(objDcto.toString());
        } catch (Exception ex) {
        }

        try {
            for (int count = 0; count < 10; count++) {
                Thread.sleep(400);
                System.out.println("En ApiNETask el recuento es " + count);
            }
        } catch (InterruptedException exc) {
            System.out.println("ApiNETask interrumpudo.");
        } finally {

            

        	if (objDcto != null) {
        	    this.setJson(objDcto.toString());
        	    System.out.println(objDcto.toString());
        	} else {
        	    this.setJson(null);  // o "{}"
        	    System.out.println("No se generó JSON porque no se encontró información válida.");
        	}


            //
            System.out.println("ApiFETask terminado.");

        }
    }

    public Integer getIdDcto() {
        return idDcto;
    }

    public void setIdDcto(Integer idDcto) {
        this.idDcto = idDcto;
    }

    public String getJson() {
        return json;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public Integer getIdLocal() {
        return idLocal;
    }

    public void setIdLocal(Integer idLocal) {
        this.idLocal = idLocal;
    }

    public Integer getIdTipoOrden() {
        return idTipoOrden;
    }

    public void setIdTipoOrden(Integer idTipoOrden) {
        this.idTipoOrden = idTipoOrden;
    }

    public Integer getIndicador() {
        return indicador;
    }

    public void setIndicador(Integer indicador) {
        this.indicador = indicador;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getSistema() {
        return sistema;
    }

    public void setSistema(String sistema) {
        this.sistema = sistema;
    }
    
    public String getNombreLocal() {
		return nombreLocal;
	}

	public void setNombreLocal(String nombreLocal) {
		this.nombreLocal = nombreLocal;
	}

	
	public String getDireccionLocal() {
		return direccionLocal;
	}

	public void setDireccionLocal(String direccionLocal) {
		this.direccionLocal = direccionLocal;
	}
	
	public String getTelefonoLocal() {
		return telefonoLocal;
	}

	public void setTelefonoLocal(String telefonoLocal) {
		this.telefonoLocal = telefonoLocal;
	}

	public String getCiudadLocal() {
		return ciudadLocal;
	}

	public void setCiudadLocal(String ciudadLocal) {
		this.ciudadLocal = ciudadLocal;
	}

	public String getEmailLocal() {
		return emailLocal;
	}

	public void setEmailLocal(String emailLocal) {
		this.emailLocal = emailLocal;
	}
	
	public String getPrefijo() {
		return prefijo;
	}

	public void setPrefijo(String prefijo) {
		this.prefijo = prefijo;
	}
	
	public Integer getIdApiFinancia() {
		return idApiFinancia;
	}

	public void setIdApiFinancia(Integer idApiFinancia) {
		this.idApiFinancia = idApiFinancia;
	}

}
