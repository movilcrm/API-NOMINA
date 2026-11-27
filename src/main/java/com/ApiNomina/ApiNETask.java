package com.ApiNomina;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.text.DecimalFormat;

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
public class ApiNETask implements Runnable {
	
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
        
        
        Integer type_document_id = 9;

        //
        List<TblDctosDTO> listaDctoArr = null;        
        List<TblLocalesDTO> InfoLocal = null; //fachadaLocalBean
        
      //REDIRECCION BASE DE DATOS 
			 switch (getSistema().toLowerCase()) {
	         case "marketing":	  	        	 
	        	 System.out.println("Ingresò a marketing");
	        	 listaDctoArr = tblDctosServiceDbaquamovil.listaDctoNE(idLocal, idTipoOrden, idDcto);
	        	 InfoLocal = tblLocalesServiceDbaquamovil.listaLocalFCH(idLocal);
	        	 
	             break;
	         case "webcomercial":	  	        	 	        	 
	        	 System.out.println("Ingresò a webcomercial");
	        	 listaDctoArr = tblDctosServiceTicmov_invercolok.listaDctoNE(idLocal, idTipoOrden, idDcto);
	        	 InfoLocal = tblLocalesServiceTicmov_invercolok.listaLocalFCH(idLocal);
	        	 
	             break;
	         case "webpos":  	        	 	   
	        	 System.out.println("Ingresò a webpos");	        	 
	        	 listaDctoArr = tblDctosServiceWp_ami.listaDctoNE(idLocal, idTipoOrden, idDcto);
	        	 InfoLocal = tblLocalesServiceWp_ami.listaLocalFCH(idLocal);
	            
	             break;
	         default:
	             System.err.println("Sistema desconocido: " + getSistema());
	           }
			 
			 System.out.println("listaDctoArr es : " + listaDctoArr);
			 
			    String IdSoftwareNEDian = "";
			    Integer Id = 0;
			    String TestID = "0";
			    Integer PinSw = 0;
			    String razonSocial = "";
			    String direccion = "";
			    String telefono = "";
			    String email = "";
			    String nitNE = "";
			 
			 for (TblLocalesDTO local : InfoLocal) {
				 
				 IdSoftwareNEDian = local.getIdSoftwareNEDian();
				 Id = local.getId();
				 TestID = local.getTestID();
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
            
            org.json.JSONObject objPaid_vacation = new org.json.JSONObject();
            
            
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
            org.json.JSONObject obSeverance = new org.json.JSONObject();

            org.json.JSONArray arrHoraExtraDiurna25 = new org.json.JSONArray();
            org.json.JSONArray arrHoraExtraNocturna75 = new org.json.JSONArray();
            org.json.JSONArray arrHoraRecargoNocturna35 = new org.json.JSONArray();
            org.json.JSONArray arrSunday_and_holiday_daily_overtime = new org.json.JSONArray();
            org.json.JSONArray arrDaily_surcharge_hours_on_sundays_and_holidays = new org.json.JSONArray();
            org.json.JSONArray arrSunday_night_overtime_and_holidays = new org.json.JSONArray();
            org.json.JSONArray arrSunday_and_holidays_night_surcharge_hours = new org.json.JSONArray();
            org.json.JSONArray arrVacation = new org.json.JSONArray();
            org.json.JSONArray arrSeverance = new org.json.JSONArray();
            org.json.JSONArray arrPaidVacation = new org.json.JSONArray();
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
            org.json.JSONArray arrPrimas = new org.json.JSONArray();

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
             //   objDcto.put("sendmail", false);
                objDcto.put("sendmailtome", false);
                
                
                //novelty
                org.json.JSONObject objNovelty = new org.json.JSONObject();
                
                objNovelty.put("novelty", false);
                objNovelty.put("uuidnov", "");
               
                // Se setea al json principal                              
                objDcto.put("novelty", objNovelty);
                
                
                //period                
                String fechaInicioContrato = listaDctoArr.get(i).getFechaInicioContrato();
                String fechaInicioContratoCorta =  fechaInicioContrato.substring(0, 4) + "-" + fechaInicioContrato.substring(5, 7) + "-" + fechaInicioContrato.substring(8, 10);

                String fechaPagoInicio = listaDctoArr.get(i).getFechaPagoInicio();
                String fechaPagoInicioCorta =  fechaPagoInicio.substring(0, 4) + "-" + fechaPagoInicio.substring(5, 7) + "-" + fechaPagoInicio.substring(8, 10);
                
                String fechaPagoFin = listaDctoArr.get(i).getFechaPagoFin();
                String fechaPagoFinCorta =  fechaPagoFin.substring(0, 4) + "-" + fechaPagoFin.substring(5, 7) + "-" + fechaPagoFin.substring(8, 10);
                
                String fechaDcto = listaDctoArr.get(i).getFechaDcto();
            	String fechaDctoCorta =  fechaDcto.substring(0, 4) + "-" + fechaDcto.substring(5, 7) + "-" + fechaDcto.substring(8, 10);
            	
            	//Formateo de fecha para campos accrued y 
            	DateTimeFormatter inFmt  = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.S");
            	
                DateTimeFormatter outFmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                
                // Parsea
                LocalDateTime dt = LocalDateTime.parse(fechaDcto, inFmt);
                
                String fechaISO = dt.format(outFmt);
                
                //                    
                objPeriod.put("admision_date", fechaInicioContratoCorta);
                objPeriod.put("settlement_start_date", fechaPagoInicioCorta);
                objPeriod.put("settlement_end_date", fechaPagoFinCorta);
                objPeriod.put("worked_time", "785.00");
                objPeriod.put("issue_date", fechaDctoCorta);
                
                // Se setea al json principal                              
                objDcto.put("period", objPeriod);
                
                
                //
                objDcto.put("worker_code", listaDctoArr.get(i).getCC_Nit());
                objDcto.put("prefix", "NE");
                objDcto.put("consecutive", idDcto);
                objDcto.put("payroll_period_id", 5);
                objDcto.put("notes", "NOMINA ELECTRONICA");
                
                //worker
                org.json.JSONObject objWorker = new org.json.JSONObject();
                
                String idCliente = listaDctoArr.get(i).getIdCliente();
                
            	if (idCliente == null || idCliente.trim().isEmpty()) {
            		objWorker.put("identification_number", "99999");
                } else {
                	idCliente = idCliente.trim();

                    if (idCliente.matches("^\\d+$")) {
                        // Solo números
                    	objWorker.put("identification_number", idCliente);
                    } else if (idCliente.matches("^\\d+-\\d+$")) {
                        // Formato con guion, extraer solo el número antes del guion
                        String[] partes = idCliente.split("-");
                        objWorker.put("identification_number", partes[0]);
                    } else {
                        // Cualquier otro formato no válido
                    	objWorker.put("identification_number", "99999");
                    }
                }
                
                objWorker.put("type_worker_id", 1);
                objWorker.put("sub_type_worker_id", 1);
                objWorker.put("payroll_type_document_identification_id", 3);
                objWorker.put("municipality_id", Id);
                objWorker.put("type_contract_id", 2);
                objWorker.put("high_risk_pension", false);
              //  objWorker.put("identification_number", listaDctoArr.get(i).getIdCliente());
                objWorker.put("surname", ".");
                objWorker.put("first_name", listaDctoArr.get(i).getNombreTercero());
                objWorker.put("middle_name", " ");
                objWorker.put("address", listaDctoArr.get(i).getDireccionTercero());
                objWorker.put("integral_salarary", false);
                
                String salarioFormat = Sf2.format(listaDctoArr.get(i).getVrSalarioBasico()).replace(',', '.');
                objWorker.put("salary", salarioFormat);
                objWorker.put("email", " ");                
                                
                // Se setea al json principal                              
                objDcto.put("worker", objWorker);
                
                //payment

                if (listaDctoArr.get(i).getIdCategoria() < 1400) {
                	
                	
                	if (listaDctoArr.get(i).getIdCategoria() == 1003) {
                		
                		// payment
                        if (listaDctoArr.get(i).getIdMedio() == xIdMedioPagoEfectivo){ 

                            // Pago Efectivo
                            objPayment.put("payment_method_id", 10);
                            objPayment.put("bank_name", "NO APLICA");
                            objPayment.put("account_type", "NO APLICA");
                            objPayment.put("account_number", "11111111");

                            // Se setea al json principal                              
                            objDcto.put("payment", objPayment);

                        } else {

                            // Pago Banco
                            objPayment.put("payment_method_id", 42);
                            objPayment.put("bank_name", listaDctoArr.get(i).getEntidadMedio());
                            objPayment.put("account_type", "Ahorro");
                            objPayment.put("account_number", listaDctoArr.get(i).getCuentaMedio());
                             // Se setea al json principal                              
                            objDcto.put("payment", objPayment);

                        }
                        
                      //payment_dates
                        objPayment_dates.put("payment_date", fechaDctoCorta);
                        arrPayment_dates.put(objPayment_dates);
                        objDcto.put("payment_dates", arrPayment_dates);
                		
                	}
                		               		               	
                	
                }
                
                System.out.println("Saliò de menor a 1400");
                
                
                

                xBandera = 2;

                
                
                // DEVENGADOS	
                 if (listaDctoArr.get(i).getIdCategoria() == 1400 && listaDctoArr.get(i).getVRVENTAUNITARIO()> 0) {

                	 
                	 objAccrued.put("worked_days", listaDctoArr.get(i).getDiasContrato());
                	// objAccrued.put("salary", listaDctoArr.get(i).getVrSalarioBasico());
                     objDcto.put("accrued", objAccrued);
                     
                     double valorDevengadoDouble = listaDctoArr.get(i).getVrVentaUnitario();                    
                     String valorDevengado = Sf2.format(valorDevengadoDouble).replace(',', '.');
                	
                	System.out.println("Ingresò a Devengado");

                    // Devengado Basico
                    if (listaDctoArr.get(i).getIdPluNE() == 1400) {

                    	String salarioFormateado = Sf2.format(listaDctoArr.get(i).getVrSalarioBasico()).replace(',', '.');
                        objAccrued.put("salary", salarioFormateado);
                        objDcto.put("accrued", objAccrued);

                    }

                    // Devengado Transporte
                    if (listaDctoArr.get(i).getIdPluNE() == 1411) {

                     //   objTransports.put("transportation_assistance", valorDevengado);
                     //   arrTransports.put(objTransports);
                        objAccrued.put("transportation_allowance", valorDevengado);
                        objDcto.put("accrued", objAccrued);

                    }
                    
                   // Devengado AuxilioTransporte Extra #Dias (otros conceptos)
                    if (listaDctoArr.get(i).getIdPluNE() == 1412) {

                        objOther_concepts.put("salary_concept", valorDevengado);
                        objOther_concepts.put("description_concept", "INGRESO POR OTROS CONCEPTOS");
                        arrOther_concepts.put(objOther_concepts);
                        objAccrued.put("other_concepts", arrOther_concepts);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado Hora Extra Diurna 25% #Horas
                    if (listaDctoArr.get(i).getIdPluNE() == 1413) {
                    	
                    	
                    	objHoraExtraDiurna25.put("start_time", fechaISO);
                    	objHoraExtraDiurna25.put("end_time", fechaISO);
                        objHoraExtraDiurna25.put("quantity", listaDctoArr.get(i).getCantidad());
                        objHoraExtraDiurna25.put("percentage", 1);
                        objHoraExtraDiurna25.put("payment", valorDevengado);
                        arrHoraExtraDiurna25.put(objHoraExtraDiurna25);
                        objAccrued.put("HEDs", arrHoraExtraDiurna25);
                        objDcto.put("accrued", objAccrued);

                    }

                    // Devengado Hora Extra Nocturna 75% #Horas
                    if (listaDctoArr.get(i).getIdPluNE() == 1414) {

                    	objHoraExtraNocturna75.put("start_time", fechaISO);
                    	objHoraExtraNocturna75.put("end_time", fechaISO);
                        objHoraExtraNocturna75.put("quantity", listaDctoArr.get(i).getCantidad());
                        objHoraExtraNocturna75.put("percentage", 2);
                        objHoraExtraNocturna75.put("payment", valorDevengado);
                        arrHoraExtraNocturna75.put(objHoraExtraNocturna75);
                        objAccrued.put("HENs", arrHoraExtraNocturna75);
                        objDcto.put("accrued", objAccrued);

                    }

                    // Devengado Hora Recargo Nocturna 35% #Horas
                    if (listaDctoArr.get(i).getIdPluNE() == 1415) {

                    	objHoraRecargoNocturna35.put("start_time", fechaISO);
                    	objHoraRecargoNocturna35.put("end_time", fechaISO);
                        objHoraRecargoNocturna35.put("quantity", listaDctoArr.get(i).getCantidad());
                        objHoraRecargoNocturna35.put("percentage", 3);
                        objHoraRecargoNocturna35.put("payment", valorDevengado);
                        arrHoraRecargoNocturna35.put(objHoraRecargoNocturna35);
                        objAccrued.put("HRNs", arrHoraRecargoNocturna35);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado sunday_and_holiday_daily_overtime
                    if (listaDctoArr.get(i).getIdPluNE() == 1416) {

                    	objSunday_and_holiday_daily_overtime.put("start_time", fechaISO);
                    	objSunday_and_holiday_daily_overtime.put("end_time", fechaISO);
                        objSunday_and_holiday_daily_overtime.put("quantity", listaDctoArr.get(i).getCantidad());
                        objSunday_and_holiday_daily_overtime.put("percentage", 4);
                        objSunday_and_holiday_daily_overtime.put("payment", valorDevengado);
                        arrSunday_and_holiday_daily_overtime.put(objSunday_and_holiday_daily_overtime);
                        objAccrued.put("HEDDFs", arrSunday_and_holiday_daily_overtime);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado daily_surcharge_hours_on_sundays_and_holidays
                    if (listaDctoArr.get(i).getIdPluNE() == 1417) {

                    	objDaily_surcharge_hours_on_sundays_and_holidays.put("start_time", fechaISO);
                    	objDaily_surcharge_hours_on_sundays_and_holidays.put("end_time", fechaISO);
                        objDaily_surcharge_hours_on_sundays_and_holidays.put("quantity", listaDctoArr.get(i).getCantidad());
                        objDaily_surcharge_hours_on_sundays_and_holidays.put("percentage", 5);
                        objDaily_surcharge_hours_on_sundays_and_holidays.put("payment", valorDevengado);
                        arrDaily_surcharge_hours_on_sundays_and_holidays.put(objDaily_surcharge_hours_on_sundays_and_holidays);
                        objAccrued.put("HRDDFs", arrDaily_surcharge_hours_on_sundays_and_holidays);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado sunday_night_overtime_and_holidays
                    if (listaDctoArr.get(i).getIdPluNE() == 1418) {

                    	objSunday_night_overtime_and_holidays.put("start_time", fechaISO);
                    	objSunday_night_overtime_and_holidays.put("end_time", fechaISO);
                        objSunday_night_overtime_and_holidays.put("quantity", listaDctoArr.get(i).getCantidad());
                        objSunday_night_overtime_and_holidays.put("percentage", 6);
                        objSunday_night_overtime_and_holidays.put("payment", valorDevengado);
                        arrSunday_night_overtime_and_holidays.put(objSunday_night_overtime_and_holidays);
                        objAccrued.put("HENDFs", arrSunday_night_overtime_and_holidays);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado sunday_and_holidays_night_surcharge_hours
                    if (listaDctoArr.get(i).getIdPluNE() == 1419) {

                    	objSunday_and_holidays_night_surcharge_hours.put("start_time", fechaISO);
                    	objSunday_and_holidays_night_surcharge_hours.put("end_time", fechaISO);
                        objSunday_and_holidays_night_surcharge_hours.put("quantity", listaDctoArr.get(i).getCantidad());
                        objSunday_and_holidays_night_surcharge_hours.put("percentage", 7);
                        objSunday_and_holidays_night_surcharge_hours.put("payment", valorDevengado);
                        arrSunday_and_holidays_night_surcharge_hours.put(objSunday_and_holidays_night_surcharge_hours);
                        objAccrued.put("HRNDFs", arrSunday_and_holidays_night_surcharge_hours);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado vacation
                    if (listaDctoArr.get(i).getIdPluNE() == 1420) {

                    	objVacation.put("start_date", fechaDctoCorta);
                    	objVacation.put("end_date", fechaDctoCorta);
                        objVacation.put("quantity", listaDctoArr.get(i).getCantidad());
                        objVacation.put("payment", valorDevengado);
                        arrVacation.put(objVacation);
                        objAccrued.put("common_vacation", arrVacation);
                        objDcto.put("accrued", objAccrued);
                    }
                    
                    // Devengado Vacaciones No Disfrutadas
                    if (listaDctoArr.get(i).getIdPluNE() == 1421) {

                    	objPaid_vacation.put("quantity", listaDctoArr.get(i).getCantidad());
                    	objPaid_vacation.put("payment", valorDevengado);
                    	arrPaidVacation.put(objPaid_vacation);
                        objAccrued.put("paid_vacation", arrPaidVacation);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado Prima servicios
                    if (listaDctoArr.get(i).getIdPluNE() == 1422) {

                        objPrimas.put("quantity", listaDctoArr.get(i).getCantidad());
                        objPrimas.put("payment", valorDevengado);
                        arrPrimas.put(objPrimas);
                        objAccrued.put("service_bonus", arrPrimas); 

                        objDcto.put("accrued", objAccrued);

                    }

                    // Devengado  cesantias
//                    if (listaDctoArr.get(i).getIdPluNE() == 1423) {
//
//                        if (!xLayoffsOk) { 
//
//                        	obSeverance.put("payment", valorDevengado);                       	
//                            xLayoffsOk = true;
//
//                        }
//                        
//                        arrSeverance.put(obSeverance);
//                        objAccrued.put("severance", arrSeverance);
//                        objDcto.put("accrued", objAccrued);
//    
//                    }
//                    
//                    
//                    //Devengado intereses cesantias
//                    if (listaDctoArr.get(i).getIdPluNE() == 1424) {
//
//
//                        if (listaDctoArr.get(i).getIdPluNE() == 1424) {
//
//                        	obSeverance.put("percentage", 12);
//                        	obSeverance.put("interest_payment", valorDevengado);
//                        	arrSeverance.put(obSeverance);
//                        	objAccrued.put("severance", arrSeverance);
//                            objDcto.put("accrued", objAccrued);
//
//                        }
//                    }
                    
                    
                    
                    boolean tieneCesantias = false;
                    boolean tieneIntereses = false;

                    // Devengado  cesantias
                    if (listaDctoArr.get(i).getIdPluNE() == 1423 && valorDevengadoDouble > 0) {
                        obSeverance.put("payment", valorDevengado);
                        tieneCesantias = true;
                    }

                    //Devengado intereses cesantias
                    if (listaDctoArr.get(i).getIdPluNE() == 1424 && valorDevengadoDouble > 0) {
                        obSeverance.put("percentage", 12);
                        obSeverance.put("interest_payment", valorDevengado);
                        tieneIntereses = true;
                    }
                    
                    
					if (tieneCesantias || tieneIntereses) {

						if (!xLayoffsOk) {

							arrSeverance.put(obSeverance);
							objAccrued.put("severance", arrSeverance);
							objDcto.put("accrued", objAccrued);
							xLayoffsOk = true;

						}

					}
                    
                    
                    
                    

                    // Devengado incapacities
                    if (listaDctoArr.get(i).getIdPluNE() == 1425) {

                    	objIncapacities.put("start_date", fechaDctoCorta);
                    	objIncapacities.put("end_date", fechaDctoCorta);
                    	objIncapacities.put("type", 3);
                        objIncapacities.put("quantity", listaDctoArr.get(i).getCantidad());
                        objIncapacities.put("payment", valorDevengado);
                        arrIncapacities.put(objIncapacities);
                        objAccrued.put("work_disabilities", arrIncapacities);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado licensings
                    if (listaDctoArr.get(i).getIdPluNE() == 1426) {

                    	objLicensings.put("start_date", fechaDctoCorta);
                    	objLicensings.put("end_date", fechaDctoCorta);
                        objLicensings.put("quantity", listaDctoArr.get(i).getCantidad());
                        objLicensings.put("payment", valorDevengado);
                        arrLicensings.put(objLicensings);
                        objAccrued.put("maternity_leave", arrLicensings);
                        objDcto.put("accrued", objAccrued);
                    }
                    
                    
                   // Devengado bonuses
                    if (listaDctoArr.get(i).getIdPluNE() == 1427) {

                        objCommissions.put("salary_bonus", valorDevengado);
                        arrCommissions.put(objCommissions);
                        objAccrued.put("bonuses", arrCommissions);
                        objDcto.put("accrued", objAccrued);
                    }
                    
                 // Devengado assistances
                    if (listaDctoArr.get(i).getIdPluNE() == 1428) {

                        objAssistances.put("salary_assistance", valorDevengado);
                        arrAssistances.put(objAssistances);
                        objAccrued.put("aid", arrAssistances);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado legal_strikes
                    if (listaDctoArr.get(i).getIdPluNE() == 1429) {

                    	objLegal_strikes.put("start_date", fechaDctoCorta);
                    	objLegal_strikes.put("end_date", fechaDctoCorta);
                        objLegal_strikes.put("quantity", listaDctoArr.get(i).getCantidad());
                        arrLegal_strikes.put(objLegal_strikes);
                        objAccrued.put("legal_strike", arrLegal_strikes);
                        objDcto.put("accrued", objAccrued);
                    }
                    
                    // Devengado compensations
                    if (listaDctoArr.get(i).getIdPluNE() == 1430) {

                        objCompensations.put("ordinary_compensation", valorDevengado);
                        objCompensations.put("extraordinary_compensation", "0.00");
                        arrCompensations.put(objCompensations);
                        objAccrued.put("compensations", arrCompensations);
                        objDcto.put("accrued", objAccrued);
                    }
                    

                    // Devengado bonuses
                    if (listaDctoArr.get(i).getIdPluNE() == 1431) {

                        objBonuses.put("paymentS", valorDevengado);
                        objBonuses.put("salary_food_payment", valorDevengado);
                        arrBonuses.put(objBonuses);
                        objAccrued.put("epctv_bonuses", arrBonuses);
                        objDcto.put("accrued", objAccrued);
                    }

                    

                    // Devengado third_party_payments
                    if (listaDctoArr.get(i).getIdPluNE() == 1432) {

                        objThird_party_payments.put("third_party_payment", valorDevengado);
                        arrThird_party_payments.put(objThird_party_payments);
                        objAccrued.put("third_party_payments", arrThird_party_payments);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado advances
                    if (listaDctoArr.get(i).getIdPluNE() == 1433) {

                        objAdvances.put("advance", valorDevengado);
                        arrAdvances.put(objAdvances);
                        objAccrued.put("advances", arrAdvances);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado endowment
                    if (listaDctoArr.get(i).getIdPluNE() == 1434) {
                        
                    	objAccrued.put("endowment", valorDevengado);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado sustainment_support
                    if (listaDctoArr.get(i).getIdPluNE() == 1435) {

                        objAccrued.put("sustenance_support", valorDevengado);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado telecommuting
                    if (listaDctoArr.get(i).getIdPluNE() == 1436) {

                        objAccrued.put("telecommuting", valorDevengado);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado company_withdrawal_bonus
                    if (listaDctoArr.get(i).getIdPluNE() == 1437) {


                    	objAccrued.put("withdrawal_bonus", valorDevengado);
                        objDcto.put("accrued", objAccrued);
                    }

                    // Devengado compensation
                    if (listaDctoArr.get(i).getIdPluNE() == 1438) {


                        objAccrued.put("compensation", valorDevengado);
                        objDcto.put("accrued", objAccrued);
                    }
                    
                    // Devengado Reintegros #Dias (otros conceptos)
                    if (listaDctoArr.get(i).getIdPluNE() == 1439) {

                        objOther_concepts.put("salary_concept", valorDevengado);
                        objOther_concepts.put("description_concept", "INGRESO POR OTROS REINTEGROS");
                        arrOther_concepts.put(objOther_concepts);
                        objAccrued.put("other_concepts", arrOther_concepts);
                        objDcto.put("accrued", objAccrued);
                    }


                    
                    // Acumular al total
                    totalDevengado += valorDevengadoDouble;
                    System.out.println("totalDevengado es --> " + totalDevengado);

                }

                // Deduccion
                if (listaDctoArr.get(i).getIdCategoria() == 1800 ) {
                	
                	System.out.println("Ingresò a Deduccion");
                	
                	 double valorDouble = listaDctoArr.get(i).getVrVentaUnitario();
                	 String valor = Sf2.format(valorDouble).replace(',', '.');

                    // Deduccion salud
                    if (listaDctoArr.get(i).getIdPluNE() == 1800) {


                    	objDeduction.put("eps_type_law_deductions_id", 1);
                        objDeduction.put("eps_deduction", Double.parseDouble(valor) <= 0 ? "0.00" : valor);
                        objDcto.put("deductions", objDeduction);

                    }

                    // Deduccion pension_fund
                    if (listaDctoArr.get(i).getIdPluNE() == 1801) {

                    	
                    	objDeduction.put("pension_type_law_deductions_id", 5);
                        objDeduction.put("pension_deduction", Double.parseDouble(valor) <= 0 ? "0.00" : valor);
                        objDcto.put("deductions", objDeduction);

                    }

                    // Deduccion Aportes Fondo Seguridad Pensional %Porcentaje
                    if (listaDctoArr.get(i).getIdPluNE() == 1802) {


                        objDeduction.put("fondosp_deduction_SP", Double.parseDouble(valor) <= 0 ? "0.00" : valor);
                        objDcto.put("deductions", objDeduction);

                    }

                    // Deduccion voluntary_pension
                    if (listaDctoArr.get(i).getIdPluNE() == 1803) {

                        objDeduction.put("voluntary_pension", Double.parseDouble(valor) <= 0 ? "0.00" : valor);
                        objDcto.put("deductions", objDeduction);

                    }

                    // Deduccion tax_lien
                    if (listaDctoArr.get(i).getIdPluNE() == 1804) {

                        objDeduction.put("withholding_at_source", Double.parseDouble(valor) <= 0 ? "0.00" : valor);
                        objDcto.put("deductions", objDeduction);

                    }

                    // Deduccion other_deductions
                    if (listaDctoArr.get(i).getIdPluNE() == 1805 && Double.parseDouble(valor) > 0) {

                        objOther_deductions.put("other_deduction", valor);
                        arrOther_deductions.put(objOther_deductions);
                        objDeduction.put("other_deductions", arrOther_deductions);
                        objDcto.put("deductions", objDeduction);

                    }
                    
                   // Acumular al total
                    totalDeducciones += valorDouble;
                }
                
                System.out.println("ITERACION");
            }
            
            
            String totalDevengadoFormat = Sf2.format(totalDevengado).replace(',', '.');
            String totalDeduccionesFormat = Sf2.format(totalDeducciones).replace(',', '.');
            
            //Total Deducciones
            objDeduction.put("deductions_total", totalDeduccionesFormat);
            objDcto.put("deductions", objDeduction);
            
            //Total Devengados
            objAccrued.put("accrued_total", totalDevengadoFormat);
            objDcto.put("accrued", objAccrued);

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
