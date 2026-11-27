package com.ApiNomina;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.ApiNomina.ApiDBTask;
import com.ApiNomina.ApiFEGenerador;
import com.ApiNomina.ApiFEGeneradorQR;
import com.ApiNomina.ApiNETask;
import com.ApiNomina.ApiGeneraPdfZipEnviaCorreo;
import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Projection.TblLocalesDTO;
import com.ApiNomina.Service.dbaquamovil.TblDctosServiceDbaquamovil;
import com.ApiNomina.Service.dbaquamovil.TblLocalesServiceDbaquamovil;
import com.ApiNomina.Service.ticmov_invercolok.TblLocalesServiceTicmov_invercolok;
import com.ApiNomina.Service.wp_ami.TblLocalesServiceWp_ami;

@Service
public class AppThreadService implements Runnable {
	
//	// Se declaran las variables qué serán los parametros
    private Integer xIdLocal  = 0;
    private Integer xIdTipoOrden = 0;
    private Integer xIdDcto = 0;
    private String xSistema = "";
    private String xTipo = "";

    
    public void setXIdLocal(int xIdLocal) {
        this.xIdLocal = xIdLocal;
    }

    public void setXIdTipoOrden(int xIdTipoOrden) {
        this.xIdTipoOrden = xIdTipoOrden;
    }
    
    
    public void setxIdDcto(int xIdDcto) {
        this.xIdDcto = xIdDcto;
    }
    
    public void setxSistema(String xSistema) {
        this.xSistema = xSistema;
    }
    
    public void setxTipo(String xTipo) {
        this.xTipo = xTipo;
    }
    
    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    TblDctosServiceDbaquamovil tblDctosServiceDbaquamovil;
    
    @Autowired
    TblLocalesServiceDbaquamovil tblLocalesServiceDbaquamovil;
    
    @Autowired
    TblLocalesServiceTicmov_invercolok tblLocalesServiceTicmov_invercolok;
    
    @Autowired
    TblLocalesServiceWp_ami tblLocalesServiceWp_ami; 
    
    
    private static String json;
	
       @Override
	   public void run() {
		   
		 System.out.println("xIdLocal en AppThreadService es " + xIdLocal);
		 System.out.println("xIdTipoOrden en AppThreadService es " + xIdTipoOrden);
		 System.out.println("xIdDcto en AppThreadService es " + xIdDcto);
		 System.out.println("xSistema en AppThreadService es " + xSistema);
		 

		 
		    int xTipoProceso = 1;       // swiche envios new (1) / recupera (2)
	        int xProceso_new = 1;       // nuevos envios
	        int xProceso_qry = 2;       // recupera de qry envvios cupe + qr + zip
	        int xProceso_reg = 3;       // recupera de qry envvios cupe + qr + zip  
	        
	       // TODO code application logic here
	        String xCharSeparator = File.separator;
	        String xFileGeneral = "";
	        
	       // Linux
	        if (xCharSeparator.compareTo("/") == 0) {

	            // Linux /home/sw/FileGral/aquamovil              
	        	xFileGeneral = "/home/sw" + xCharSeparator + "FileGral" + xCharSeparator;

	        } else {

	            // Windows                     
	        	xFileGeneral = "c:" + xCharSeparator + "proyectoWeb" + xCharSeparator + "FileGral" + xCharSeparator ;

	        }
	        
	        
	        
	        
	      //-- Contantes
	        String TOKEN_REQUEST_URL = "";
	        String TOKEN_BASIC_HIJO = "";
	        String RESOLUCION = "";
	        String PREFIJO = "";
	        String ID_spdID = "";
	        int ID_RESOLUCIONNC = 0;
	        int ID_RESOLUCIONND = 0;
	        String PREFIJO_DCTO = "";
	        String NOMBRE_LOCAL = ""; 
	        String DIRECCION_LOCAL = ""; 
	        String TELEFONO_LOCAL = "";
	        Integer IDCIUDAD_LOCAL = 0;
	        String EMAIL_LOCAL = "";
	        String PATH_REPORT = "";
	        String PATH_IMAGEN = "";
	        int spdPIN = 0;

	        //-- Contantes
	        int xIndicador = 1;
	        int xIdTipoOrdenNomina = 8;
	        int xIdTipoOrdenNC = 29;

	        //
	        boolean xEOF = false;

	        // estado envioFE
	        int xEstadoFEDcto_sinProceso = 0;
	        int xEstadoFEDcto_finalizaOK = 2;
	        int xEstadoFEDcto_finalizaERROR = 3;
	        int xEstadoFEDcto_finaliza = xEstadoFEDcto_finalizaERROR;
	        
	        int idCaja = 1;
	        
	        List<TblLocalesDTO> infoLocal = null;
	        
			 //REDIRECCION BASE DE DATOS 
			 switch (xSistema.toLowerCase()) {
	         case "marketing":	        	 
	        	 System.out.println("Ingresò a marketing");
	        	  infoLocal = tblLocalesServiceDbaquamovil.ObtenerLocal(xIdLocal, idCaja);	        	 	        	 
	        	 
	             break;
	         case "webcomercial":	        	 	        	 
	        	 System.out.println("Ingresò a webcomercial");
                 infoLocal = tblLocalesServiceTicmov_invercolok.ObtenerLocal(xIdLocal, idCaja);	        	 

	             break;
	         case "webpos":	        	 	   
	        	 System.out.println("Ingresò a webpos");
	        	 infoLocal = tblLocalesServiceWp_ami.ObtenerLocal(xIdLocal, idCaja);	        	 
	            
	             break;
	         default:
	             System.err.println("Sistema desconocido: " + xSistema);
	           }
			 
			 //Obtenemos los datos del local
			 for(TblLocalesDTO local : infoLocal ) {
	 	        	
	        	 TOKEN_BASIC_HIJO = local.getToken();
	             NOMBRE_LOCAL = local.getNombreLocal(); 
	             DIRECCION_LOCAL = local.getDireccion();
	             TELEFONO_LOCAL = local.getTelefono();
	             EMAIL_LOCAL = local.getEmail();
	             RESOLUCION = local.getResolucion();
	             PREFIJO = local.getPrefijo();
	             PATH_REPORT = local.getPathReport();
	 	         PATH_IMAGEN = local.getPathImagen();
	        }

			 System.out.println("TOKEN_BASIC_HIJO es " + TOKEN_BASIC_HIJO);
			 System.out.println("NOMBRE_LOCAL es " + NOMBRE_LOCAL);

	        
	        List<Integer> listaDctoArr = null;

	        Map<Integer, String> jsonPorDcto = new HashMap<>();
	        Map<Integer, String> REQUEST_URL_PorDcto = new HashMap<>();
	     // xProceso_new ( documentos que enviamos x 1era vez )   
//	       do {
	    	   
	    	// NOMINA 
	           if (xTipo.equals("nomina")) {
               
	              //String urlNomina = "http://78.46.19.158/api/ubl2.1/payroll";
	              
	             //NUEVO-SERVIDOR
	              String urlNomina = "http://157.90.83.152:81/api/ubl2.1/payroll";
	               

	                   // #1--Genera Json
	            	   //ApiFETask miHilo1 = ApiFETask.crearYComenzar("#1-Genera Json FRA SPD");
	            	   
	            	   ApiNETask miHilo1 = applicationContext.getBean(ApiNETask.class);

	                   //
	            	   miHilo1.setSistema(xSistema);
	                   miHilo1.setIdLocal(xIdLocal);
	                   miHilo1.setIdTipoOrden(xIdTipoOrdenNomina);
	                   miHilo1.setIdDcto(xIdDcto);
	                   miHilo1.setIndicador(xIndicador);
	                   miHilo1.setNombreLocal(NOMBRE_LOCAL);
	                   miHilo1.setDireccionLocal(DIRECCION_LOCAL);                   
	                   miHilo1.setTelefonoLocal(TELEFONO_LOCAL);
	                   miHilo1.setEmailLocal(EMAIL_LOCAL);
	                   miHilo1.setResolucion(RESOLUCION);
	                   miHilo1.setPrefijo(PREFIJO);
	                   
	                   // Ejecutar en un hilo nuevo
	                   Thread thread = new Thread(miHilo1, "#1-Genera Json FRA SPD");
	                   thread.start();

	                   // Esperar a que el hilo termine
	                   try {
	                       thread.join();
	                   } catch (InterruptedException e) {
	                       e.printStackTrace();
	                   }

	                   // listaDctoArr.get(xIndice).setJson(miHilo1.getJson());
	                   
	                   Integer idDcto = xIdDcto;
	                   String jsonGenerado = miHilo1.getJson(); //Obtenemos el JSON generado
	                   
	                   
	                   System.out.println("idDcto generado es " + idDcto);
	                   System.out.println("jsonGenerado es " + jsonGenerado);

	           
	               
	               
	               
	            // VALIDACIÓN: Si la lista está vacía
	               if (jsonGenerado == null || jsonGenerado.isEmpty()) {
	                   System.out.println("⚠ No hay documentos para procesar.");
	                   xEOF = true;
	                   return;
	               }



		                String exception = "ok";  
		                
		                org.json.JSONObject jsonObject = null;
		                
		                int xEnvioFE = 0;
		                System.out.println("TOKEN_BASIC_HIJO es " + TOKEN_BASIC_HIJO);

		                	
		                    String json = jsonGenerado; // Obtenemos el json del idDcto  guardado en el Map
		                    System.out.println("json es " + json);
		                    
		                    String URL = urlNomina;

		                    // #2-Envia DIAN	                	
		                	ApiFEGenerador miHilo2 = applicationContext.getBean(ApiFEGenerador.class);
		                	
		                	System.out.println("URL es " + URL);

		                    miHilo2.setToken(TOKEN_BASIC_HIJO);
		                    miHilo2.setLink(URL);
		                    miHilo2.setJson(json);	                    
		                    
		                    // Ejecutar en un hilo nuevo
			                Thread thread2 = new Thread(miHilo2, "#2-Envia DIAN");
			                thread2.start();
			                
			                // Esperar a que el hilo termine
			                   try {
			                	   thread2.join();
			                   } catch (InterruptedException e) {
			                       e.printStackTrace();
			                   }

		                    //Se obtiene respuesta de la DIAN
		                    String xReponse = miHilo2.getJsonresponse();

		                    //         
		                    int xEnvioFE_Dian = 2; //con FE Dian ( cufe + qr + zip )         
		                    int xEnvioFE_error = 3; // rechazada Dian
		                    int xEnvioFE_ok = 1; // Pdf + qr + zip             
		                    int xEnvioFE_mail = 4; // enviada mail         
		                    int xEnvioFE_cumplido = 5; // enviada mail    
		                    
	                        
		                    // Valida si json es vacio o null 
		                    if (json != null && !json.trim().isEmpty() && !json.trim().equals("{}")) {
		                    	
		                    //
		                    if (xReponse.compareTo("ERROR") != 0) {
		                    	System.out.println("Ingresò al if despues de respuesta");

		                        //Se configura la respuesta en un json 
		                        jsonObject = new org.json.JSONObject(xReponse);
		                        
		                        
		                     // Validación de "success": false
		                        if (jsonObject.has("success") && !jsonObject.getBoolean("success")) {
		                            System.out.println("❌ Error en respuesta DIAN: success = false");
		                            exception = "rechazada DIAN";
		                            xEnvioFE = xEnvioFE_error;

		                            // #3-Actualiza BD
		    		                ApiDBTask miHilo3 = applicationContext.getBean(ApiDBTask.class);

		    		                //
		    		                miHilo3.setIdLocal(xIdLocal);
		    		                miHilo3.setIdTipoOrden(xIdTipoOrden);
		    		                miHilo3.setIndicador(xIndicador);
		    		                
		    		                //Obtenemos la respuesta de la DIAN 
                                    JSONObject respuesta = jsonObject ;
                                    System.out.println("respuesta esssss: " + respuesta);
                                    
		    		                String message = "";
		    		                String cune = "";
		    		                
		    		                if (respuesta != null) {
		    		                  message = respuesta.get("message").toString();		    		   	            
		    		                    
		    		                }		    		                
		    		                
		    		                // Validamos si ya fue enviando antes
		    		                if (message.contains("Este documento ya fue enviado anteriormente")) {
		    		                	//Obtebemos el cune
		    		                	cune = respuesta.get("cune").toString();	
		    		                	xEnvioFE = xEnvioFE_cumplido;
		    		                }else {
		    		                	
		    		                	xEnvioFE = xEnvioFE_error;
		    		                }

		    		                String Qr = "";
		    		                String Zip = "";
		    		                           		    		                
		    		                miHilo3.setIdDcto(xIdDcto); // iddcto   
		    		                miHilo3.setCufe(cune);
		    		                miHilo3.setQr(Qr);
		    		                miHilo3.setZip(Zip);
		    		                miHilo3.setEnvioFE(xEnvioFE); 
		    		                miHilo3.setxSistema(xSistema);

		    		               // Ejecutar en un hilo nuevo
		    		                Thread threadBD = new Thread(miHilo3, "#3-Actualiza BD");
		    		                threadBD.start();
		    		                
		    		                // Esperar a que el hilo termine
		    		                   try {
		    		                	   threadBD.join();
		    		                   } catch (InterruptedException e) {
		    		                       e.printStackTrace();
		    		                   }
		                            
		                            return; 
		                            
		                        }
		                        
		                        org.json.JSONObject ResponseDian = jsonObject.getJSONObject("ResponseDian");
		                        org.json.JSONObject Envelope = ResponseDian.getJSONObject("Envelope");
		                        org.json.JSONObject body = Envelope.getJSONObject("Body");
		                        org.json.JSONObject response = body.getJSONObject("SendNominaSyncResponse");
		                        org.json.JSONObject result = response.getJSONObject("SendNominaSyncResult");

		                        boolean xIsValid = Boolean.parseBoolean(result.getString("IsValid"));
		                        

		                        if (xIsValid) {	                        		                        	
		                        	// No hay errores, se procesó correctamente
		                            System.out.println("Documento aceptado por la DIAN");

		                            //Guardamos la respuesta en el map
		                            
		                            //xEnvioFE = xEnvioFE_Dian;
		                            xEstadoFEDcto_finaliza = xEstadoFEDcto_finalizaOK;
		                            
		                            if (xSistema.equals("webcomercial") || xSistema.equals("webpos") ) {
		                            	
		                            	xEnvioFE = xEnvioFE_cumplido;
		                            	
		                            }
		                            
                                    if (xSistema.equals("marketing") ) {
		                            	
		                            	xEnvioFE = xEnvioFE_Dian;
		                            	
		                            }
		                            
		                            // #3-Actualiza BD
		                            ApiDBTask miHilo3 = applicationContext.getBean(ApiDBTask.class);
		    		                
		    		                //
		    		                miHilo3.setIdLocal(xIdLocal);
		    		                miHilo3.setIdTipoOrden(xIdTipoOrden);
		    		                miHilo3.setIndicador(xIndicador);

		    		                //         
		    		                
		    		                JSONObject respuesta = jsonObject ;
		    		                
		    		                String cune = "";
		    		                String Qr = "";
		    		                String Zip = "";
		    		                
		    		                if (respuesta != null) {

		    		                  cune = respuesta.get("cune").toString();
		    		   	              Qr = respuesta.get("QRStr").toString();
		    		   	              Zip = respuesta.get("attacheddocument").toString();
		    		   	            
		    		                    
		    		                }
		    		                                		    		                
		    		                miHilo3.setIdDcto(xIdDcto); // iddcto   
		    		                miHilo3.setCufe(cune);
		    		                miHilo3.setQr(Qr);
		    		                miHilo3.setZip(Zip);
		    		                miHilo3.setEnvioFE(xEnvioFE); 
		    		                miHilo3.setxSistema(xSistema);


		    		               // Ejecutar en un hilo nuevo
		    		                Thread thread3 = new Thread(miHilo3, "#3-Actualiza BD");
		    		                thread3.start();
		    		                
		    		                // Esperar a que el hilo termine
		    		                   try {
		    		                	   thread3.join();
		    		                   } catch (InterruptedException e) {
		    		                       e.printStackTrace();
		    		                   }
		    		                   
		    		                   
		    		                   
		    		                // #4-GeneradorQR
		    			                if (exception.equals("ok")) {

		    			                    //
		    			                    //ApiSoenacFEGeneradorQR miHilo4 = ApiSoenacFEGeneradorQR.crearYComenzar("#4-GeneradorQR");
		    			                    ApiFEGeneradorQR miHilo4 = applicationContext.getBean(ApiFEGeneradorQR.class);
		    			                    	                    

		    			                    //
		    			                    miHilo4.setIdLocal(xIdLocal);
		    			                    miHilo4.setIdTipoOrden(xIdTipoOrden);
		    			                    miHilo4.setIndicador(xIndicador);
		    			                    miHilo4.setIdDcto(xIdDcto);
		    			                    miHilo4.setxFileGeneral(xFileGeneral);
		    			                    miHilo4.setCharSeparator(xCharSeparator);
		    			                    miHilo4.setZip(respuesta.get("attacheddocument").toString());
		    			                    miHilo4.setxSistema(xSistema);

		    			       

		    			                    // Ejecutar en un hilo nuevo
		    				                Thread threadHilo4 = new Thread(miHilo4, "#4-GeneradorQR");
		    				                threadHilo4.start();
		    				                
		    				                // Esperar a que el hilo termine
		    				                   try {
		    				                	   threadHilo4.join();
		    				                   } catch (InterruptedException e) {
		    				                       e.printStackTrace();
		    				                   }

		    			                }        
		                            
		                            
		                            
		                        	

		                        } else {
		                        	 // Hay errores en la respuesta de la DIAN
		                            
		                            System.out.println("❌ Documento rechazado por la DIAN");
		                            System.out.println("➡ StatusMessage: " + result.optString("StatusMessage"));
		                            System.out.println("➡ ErrorMessage: " + result.optJSONObject("ErrorMessage").optString("string"));

		                            
		                            exception = "rechazada DIAN";
		                            xEnvioFE = xEnvioFE_error;
		                            
		                         // #3-Actualiza BD
		                            ApiDBTask miHilo3 = applicationContext.getBean(ApiDBTask.class);
		    		                
		    		                //
		    		                miHilo3.setIdLocal(xIdLocal);
		    		                miHilo3.setIdTipoOrden(xIdTipoOrden);
		    		                miHilo3.setIndicador(xIndicador);

		    		                //         
		    		                
		    		                JSONObject respuesta = jsonObject ;
		    		                
		    		                String cune = "";
		    		                String Qr = "";
		    		                String Zip = "";
		    		                
		    		                if (respuesta != null) {

		    		                  cune = respuesta.get("cune").toString();
		    		   	              Qr = respuesta.get("QRStr").toString();
		    		   	              Zip = respuesta.get("attacheddocument").toString();
		    		   	            
		    		                    
		    		                }
		    		                                		    		                
		    		                miHilo3.setIdDcto(xIdDcto); // iddcto   
		    		                miHilo3.setCufe(cune);
		    		                miHilo3.setQr(Qr);
		    		                miHilo3.setZip(Zip);
		    		                miHilo3.setEnvioFE(xEnvioFE); 
		    		                miHilo3.setxSistema(xSistema);


		    		               // Ejecutar en un hilo nuevo
		    		                Thread thread3 = new Thread(miHilo3, "#3-Actualiza BD");
		    		                thread3.start();
		    		                
		    		                // Esperar a que el hilo termine
		    		                   try {
		    		                	   thread3.join();
		    		                   } catch (InterruptedException e) {
		    		                       e.printStackTrace();
		    		                   }
		                            
		                            
		                        }

		                      } else {

		                          //                 
		                           exception = "rechazada DIAN";
		                          xEnvioFE = xEnvioFE_error;

		                     }
		                    
		                  } else {

		                     //   
		                	 System.out.println("JSON VACIO O NULL");
		                     exception = "rechazada DIAN";
		                     xEnvioFE = xEnvioFE_error;

		                  }
		                    
	               
	           }  //FIN NOMINA 
	           
	           
	           
	          // AJUSTE NOMINA 
	           if (xTipo.equals("ajuste")) {
               
	              String urlAjuste = "http://78.46.19.158/api/ubl2.1/payroll-adjust-note";
	               

	                   // #1--Genera Json
	            	   //ApiFETask miHilo1 = ApiFETask.crearYComenzar("#1-Genera Json FRA SPD");
	            	   
	                  ApiEliminaNETask miHilo1 = applicationContext.getBean(ApiEliminaNETask.class);

	                   //
	            	   miHilo1.setSistema(xSistema);
	                   miHilo1.setIdLocal(xIdLocal);
	                   miHilo1.setIdTipoOrden(xIdTipoOrdenNomina);
	                   miHilo1.setIdDcto(xIdDcto);
	                   miHilo1.setIndicador(xIndicador);
	                   miHilo1.setNombreLocal(NOMBRE_LOCAL);
	                   miHilo1.setDireccionLocal(DIRECCION_LOCAL);                   
	                   miHilo1.setTelefonoLocal(TELEFONO_LOCAL);
	                   miHilo1.setEmailLocal(EMAIL_LOCAL);
	                   miHilo1.setResolucion(RESOLUCION);
	                   miHilo1.setPrefijo(PREFIJO);
	                   
	                   // Ejecutar en un hilo nuevo
	                   Thread thread = new Thread(miHilo1, "#1-Genera Json");
	                   thread.start();

	                   // Esperar a que el hilo termine
	                   try {
	                       thread.join();
	                   } catch (InterruptedException e) {
	                       e.printStackTrace();
	                   }

	                   // listaDctoArr.get(xIndice).setJson(miHilo1.getJson());
	                   
	                   Integer idDcto = xIdDcto;
	                   String jsonGenerado = miHilo1.getJson(); //Obtenemos el JSON generado
	                   
	                   
	                   System.out.println("idDcto generado es " + idDcto);
	                   System.out.println("jsonGenerado es " + jsonGenerado);

	           
	               
	               
	               
	            // VALIDACIÓN: Si la lista está vacía
	               if (jsonGenerado == null || jsonGenerado.isEmpty()) {
	                   System.out.println("⚠ No hay documentos para procesar.");
	                   xEOF = true;
	                   return;
	               }



		                String exception = "ok";  
		                
		                org.json.JSONObject jsonObject = null;
		                
		                int xEnvioFE = 0;
		                System.out.println("TOKEN_BASIC_HIJO es " + TOKEN_BASIC_HIJO);

		                	
		                    String json = jsonGenerado; // Obtenemos el json del idDcto  guardado en el Map
		                    System.out.println("json es " + json);
		                    
		                    String URL = urlAjuste;

		                    // #2-Envia DIAN	                	
		                	ApiFEGenerador miHilo2 = applicationContext.getBean(ApiFEGenerador.class);
		                	
		                	System.out.println("URL es " + URL);

		                    miHilo2.setToken(TOKEN_BASIC_HIJO);
		                    miHilo2.setLink(URL);
		                    miHilo2.setJson(json);	                    
		                    
		                    // Ejecutar en un hilo nuevo
			                Thread thread2 = new Thread(miHilo2, "#2-Envia DIAN");
			                thread2.start();
			                
			                // Esperar a que el hilo termine
			                   try {
			                	   thread2.join();
			                   } catch (InterruptedException e) {
			                       e.printStackTrace();
			                   }

		                    //Se obtiene respuesta de la DIAN
		                    String xReponse = miHilo2.getJsonresponse();

		                    //         
		                    int xEnvioFE_Dian = 2; //con FE Dian ( cufe + qr + zip )         
		                    int xEnvioFE_error = 3; // rechazada Dian
		                    int xEnvioFE_ok = 1; // Pdf + qr + zip             
		                    int xEnvioFE_mail = 4; // enviada mail         
		                    int xEnvioFE_cumplido = 5; // enviada mail    
		                    int xEnvioFE_Eliminar = 6; // eliminar nomina electronica 
		                    
	                        
		                    // Valida si json es vacio o null 
		                    if (json != null && !json.trim().isEmpty() && !json.trim().equals("{}")) {
		                    	
		                    //
		                    if (xReponse.compareTo("ERROR") != 0) {
		                    	System.out.println("Ingresò al if despues de respuesta");

		                        //Se configura la respuesta en un json 
		                        jsonObject = new org.json.JSONObject(xReponse);
		                        
		                        
		                     // Validación de "success": false
		                        if (jsonObject.has("success") && !jsonObject.getBoolean("success")) {
		                            System.out.println("❌ Error en respuesta DIAN: success = false");
		                            exception = "rechazada DIAN";
		                            xEnvioFE = xEnvioFE_error;

		                            // #3-Actualiza BD
		    		                ApiDBTask miHilo3 = applicationContext.getBean(ApiDBTask.class);

		    		                //
		    		                miHilo3.setIdLocal(xIdLocal);
		    		                miHilo3.setIdTipoOrden(xIdTipoOrden);
		    		                miHilo3.setIndicador(xIndicador);
		    		                
		    		                //Obtenemos la respuesta de la DIAN 
                                    JSONObject respuesta = jsonObject ;
                                    System.out.println("respuesta esssss: " + respuesta);
                                    
		    		                String message = "";
		    		                String cune = "";
		    		                
		    		                if (respuesta != null) {
		    		                  message = respuesta.get("message").toString();		    		   	            
		    		                    
		    		                }		    		                
		    		                
		    		                // Validamos si ya fue enviando antes
		    		                if (message.contains("Este documento ya fue enviado anteriormente")) {
		    		                	//Obtebemos el cune
		    		                	cune = respuesta.get("cune").toString();	
		    		                	xEnvioFE = xEnvioFE_Eliminar;
		    		                }else {
		    		                	
		    		                	xEnvioFE = xEnvioFE_error;
		    		                }

		    		                String Qr = "";
		    		                String Zip = "";
		    		                           		    		                
		    		                miHilo3.setIdDcto(xIdDcto); // iddcto   
		    		                miHilo3.setCufe(cune);
		    		                miHilo3.setQr(Qr);
		    		                miHilo3.setZip(Zip);
		    		                miHilo3.setEnvioFE(xEnvioFE); 
		    		                miHilo3.setxSistema(xSistema);

		    		               // Ejecutar en un hilo nuevo
		    		                Thread threadBD = new Thread(miHilo3, "#3-Actualiza BD");
		    		                threadBD.start();
		    		                
		    		                // Esperar a que el hilo termine
		    		                   try {
		    		                	   threadBD.join();
		    		                   } catch (InterruptedException e) {
		    		                       e.printStackTrace();
		    		                   }
		                            
		                            return; 
		                            
		                        }
		                        
		                        org.json.JSONObject ResponseDian = jsonObject.getJSONObject("ResponseDian");
		                        org.json.JSONObject Envelope = ResponseDian.getJSONObject("Envelope");
		                        org.json.JSONObject body = Envelope.getJSONObject("Body");
		                        org.json.JSONObject response = body.getJSONObject("SendNominaSyncResponse");
		                        org.json.JSONObject result = response.getJSONObject("SendNominaSyncResult");

		                        boolean xIsValid = Boolean.parseBoolean(result.getString("IsValid"));
		                        

		                        if (xIsValid) {	                        		                        	
		                        	// No hay errores, se procesó correctamente
		                            System.out.println("Documento aceptado por la DIAN");

		                            //Guardamos la respuesta en el map
		                            
		                            xEnvioFE = xEnvioFE_Eliminar;
		                            xEstadoFEDcto_finaliza = xEstadoFEDcto_finalizaOK;
		                            
		                            // #3-Actualiza BD
		                            ApiDBTask miHilo3 = applicationContext.getBean(ApiDBTask.class);
		    		                
		    		                //
		    		                miHilo3.setIdLocal(xIdLocal);
		    		                miHilo3.setIdTipoOrden(xIdTipoOrden);
		    		                miHilo3.setIndicador(xIndicador);

		    		                //         
		    		                
		    		                JSONObject respuesta = jsonObject ;
		    		                
		    		                String cune = "";
		    		                String Qr = "";
		    		                String Zip = "";
		    		                
		    		                if (respuesta != null) {

		    		                  cune = respuesta.get("cune").toString();
		    		   	              Zip = respuesta.get("attacheddocument").toString();
		    		   	            
		    		                    
		    		                }
		    		                                		    		                
		    		                miHilo3.setIdDcto(xIdDcto); // iddcto   
		    		                miHilo3.setCufe(cune);
		    		                miHilo3.setQr(Qr);
		    		                miHilo3.setZip(Zip);
		    		                miHilo3.setEnvioFE(xEnvioFE); 
		    		                miHilo3.setxSistema(xSistema);


		    		               // Ejecutar en un hilo nuevo
		    		                Thread thread3 = new Thread(miHilo3, "#3-Actualiza BD");
		    		                thread3.start();
		    		                
		    		                // Esperar a que el hilo termine
		    		                   try {
		    		                	   thread3.join();
		    		                   } catch (InterruptedException e) {
		    		                       e.printStackTrace();
		    		                   }

		                        	

		                        } else {
		                        	 // Hay errores en la respuesta de la DIAN
		                            
		                            System.out.println("❌ Documento rechazado por la DIAN");
		                            System.out.println("➡ StatusMessage: " + result.optString("StatusMessage"));
		                            System.out.println("➡ ErrorMessage: " + result.optJSONObject("ErrorMessage").optString("string"));

		                            //Guardamos la respuesta en el map
		                            
		                            exception = "rechazada DIAN";
		                            xEnvioFE = xEnvioFE_error;
		                        }

		                      } else {

		                          //                 
		                           exception = "rechazada DIAN";
		                          xEnvioFE = xEnvioFE_error;

		                     }
		                    
		                  } else {

		                     //   
		                	 System.out.println("JSON VACIO O NULL");
		                     exception = "rechazada DIAN";
		                     xEnvioFE = xEnvioFE_error;

		                  }
		                    
	               
	           }  //FIN NOMINA 
	           
	           
	           

	      
	       
	       
	        
	        
	 }   
		 
	 
	 
	 public static String getJson() {
	        return json;
	    }

	    public static void setJson(String aJson) {
	        json = aJson;
	    }

}
