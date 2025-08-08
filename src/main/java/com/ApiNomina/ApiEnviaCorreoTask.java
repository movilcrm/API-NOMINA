package com.ApiNomina;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Repository.ticmov_invercolok.TblDctosRepoTicmov_invercolok;
import com.ApiNomina.Service.dbaquamovil.TblDctosServiceDbaquamovil;
import com.ApiNomina.Service.dbaquamovil.TblLocalesServiceDbaquamovil;
import com.ApiNomina.Service.ticmov_invercolok.TblLocalesServiceTicmov_invercolok;
import com.ApiNomina.Service.wp_ami.TblLocalesServiceWp_ami;
import com.mailjet.client.ClientOptions;
import com.mailjet.client.MailjetClient;
import com.mailjet.client.MailjetRequest;
import com.mailjet.client.MailjetResponse;
import com.mailjet.client.resource.Emailv31;

@Component
public class ApiEnviaCorreoTask implements Runnable {
	
	 Thread hilo;
	// Se declaran las variables qué serán los parametros
		private int xIdLocal = 0;
		private String xAsunto = "";
		private String xContenidoCorreo = "";
		private String xMailPathFile = "";
		private int xIdDcto = 0;
		private String xFileName = "";
		private String xToAddress = "";
		private String xMailHtmlPart = ""; // xTextoEmail
		private String xPathZippdfxml = "";
		private String xSistema = "";
		
		
       


	


		@Autowired
		TblLocalesServiceDbaquamovil tblLocalesServiceDbaquamovil;

		@Autowired
		TblLocalesServiceTicmov_invercolok tblLocalesServiceTicmov_invercolok;

		@Autowired
		TblLocalesServiceWp_ami tblLocalesServiceWp_ami;
		
		@Autowired
		TblDctosRepoTicmov_invercolok tblDctosRepoTicmov_invercolok;

		// key mailjet
		private String xMJ_APIKEY_PUBLIC = "c88606cc07fc94e93469bf9a9a0ab79b";
		private String xMJ_APIKEY_PRIVATE = "32038e61d1d8a3205bd8847141a3dfd4";
	    
	    
	    @Override
	    public void run() {

	    	System.out.println("xIdLocal en Mailjet es : " + xIdLocal);
			System.out.println("xAsunto en Mailjet es : " + xAsunto);
			System.out.println("xContenidoCorreo en Mailjet es : " + xContenidoCorreo);
			System.out.println("xMailPathFile en Mailjet es : " + xMailPathFile);
			System.out.println("xIdDcto en Mailjet es : " + xIdDcto);
			System.out.println("xFileName en Mailjet es : " + xFileName);
			System.out.println("xToAddress en Mailjet es : " + xToAddress);
			System.out.println("xMailHtmlPart en Mailjet es : " + xMailHtmlPart);
			System.out.println("xPathZippdfxml en Mailjet es : " + xPathZippdfxml);

			int xRetornoError = 9000000;
			int xRetorno = xRetornoError;
			
			
			MailjetClient client;
			MailjetRequest request;
			MailjetResponse response;

			client = new MailjetClient(xMJ_APIKEY_PUBLIC, xMJ_APIKEY_PRIVATE, new ClientOptions("v3.1"));
			
			request = null;
			
			try {

				

				// Se obtienen las Key de Mailjet y se guardan en client
				

				// --
				String xNameTo = "";
				 String xTextPart = xContenidoCorreo;
				//String xTextPart = "CORREO PRUEBA";
				 String xMailFrom = ""; // Este lo obtengo de (email) del idLocal de la DB
				 String xMailNombreLocal = "";
				 
				//REDIRECCION BASE DE DATOS 
	  		      switch (xSistema.toLowerCase()) {
	                case "marketing":	  	        	 
	          	    System.out.println("Ingresò a marketing");
	          	     xMailFrom = tblLocalesServiceDbaquamovil.ObtenerEmail(xIdLocal);
	                  break;
	                case "webcomercial":	  	        	 	        	 
	          	    System.out.println("Ingresò a webcomercial xAgendaLog");		  	        	 
	          	    xMailFrom = tblLocalesServiceTicmov_invercolok.ObtenerEmail(xIdLocal);
	          	    xMailNombreLocal = tblLocalesServiceTicmov_invercolok.ObtenerRazonSocial(xIdLocal);
	          	  
	                  break;
	                case "webpos":  	        	 	   
	          	    System.out.println("Ingresò a webpos xAgendaLog");	  	
	          	    xMailFrom = tblLocalesServiceWp_ami.ObtenerEmail(xIdLocal);
	          	    xMailNombreLocal = tblLocalesServiceWp_ami.ObtenerRazonSocial(xIdLocal);
	              
	                  break;
	                default:
	                  System.err.println("Sistema desconocido: " + xSistema);
	                  }


				String xMailTo = "arcoesteb@live.com";
				String xMailSubjet = xAsunto;

				System.out.println("xMailFrom en Mailjet es : " + xMailFrom);
				System.out.println("xMailNombreLocal en Mailjet es : " + xMailNombreLocal);
				System.out.println("xPathZippdfxml es : ------------" + xPathZippdfxml);
				System.out.println("xMailHtmlPart es : ------------" + xMailHtmlPart);

				// create a file object for the current location
				File file = new File(xPathZippdfxml + xIdDcto + ".zip");

				boolean xExiteFile = file.exists();

				System.out.println("xExiteFile es : ------------" + xExiteFile);
				System.out.println("file es : ------------" + file);

				// if(xMailHtmlPart == null || xMailHtmlPart.isEmpty() || xPathZippdfxml == null
				// || xPathZippdfxml.isEmpty()) {
				
				
				
				if (!xExiteFile) {
					
					
					java.nio.file.Path pdfPath = java.nio.file.Paths.get(xMailPathFile);

					byte[] filecontent = null;
					try {
						filecontent = java.nio.file.Files.readAllBytes(pdfPath);
					} catch (IOException ex) { }

					//
					String fileData = com.mailjet.client.Base64.encode(filecontent);

					request = new MailjetRequest(Emailv31.resource)
							.property(Emailv31.MESSAGES,
									new JSONArray()
											.put(new JSONObject()
													.put(Emailv31.Message.FROM,
															new JSONObject().put("Email", xMailFrom).put("Name",
																	xMailNombreLocal))
													.put(Emailv31.Message.TO,
															new JSONArray().put(new JSONObject().put("Email", xToAddress)
																	.put("Name", xNameTo)))
													.put(Emailv31.Message.ATTACHMENTS, new JSONArray()
															.put(new JSONObject().put("ContentType", "application/pdf")
																	.put("Filename", xFileName)
																	.put("Base64Content", fileData)))
													.put(Emailv31.Message.SUBJECT, xMailSubjet)
													.put(Emailv31.Message.TEXTPART, xTextPart)
													.put(Emailv31.Message.HTMLPART, xMailHtmlPart)
													.put(Emailv31.Message.CUSTOMID, "AppGettingStartedTest")));

					response = client.post(request);
					System.out.println(response.getStatus());
					System.out.println(response.getData());

					//
					xRetorno = response.getStatus();


					return;
				} else {

					java.nio.file.Path pdfPath = java.nio.file.Paths.get(xMailPathFile);

					byte[] filecontent = null;
					try {
						filecontent = java.nio.file.Files.readAllBytes(pdfPath);
					} catch (IOException ex) {
					}

					//
					String fileData = com.mailjet.client.Base64.encode(filecontent);

					// --
					java.nio.file.Path zipPath = java.nio.file.Paths.get(xPathZippdfxml + xIdDcto + ".zip");

					byte[] fileZipcontent = null;

					fileZipcontent = java.nio.file.Files.readAllBytes(zipPath);

					String fileZipData = com.mailjet.client.Base64.encode(fileZipcontent);

					request = new MailjetRequest(Emailv31.resource)
							.property(Emailv31.MESSAGES,
									new JSONArray()
											.put(new JSONObject()
													.put(Emailv31.Message.FROM,
															new JSONObject().put("Email", xMailFrom).put("Name",
																	xMailNombreLocal))
													.put(Emailv31.Message.TO,
															new JSONArray().put(new JSONObject().put("Email", xToAddress)
																	.put("Name", xNameTo)))
													.put(Emailv31.Message.ATTACHMENTS, new JSONArray()
															.put(new JSONObject().put("ContentType", "application/pdf")
																	.put("Filename", xFileName)
																	.put("Base64Content", fileData))
															.put(new JSONObject().put("ContentType", "application/zip")
																	.put("Filename", xIdDcto + ".zip")
																	.put("Base64Content", fileZipData)))
													.put(Emailv31.Message.SUBJECT, xMailSubjet)
													.put(Emailv31.Message.TEXTPART, xTextPart)
													.put(Emailv31.Message.HTMLPART, xMailHtmlPart)
													.put(Emailv31.Message.CUSTOMID, "AppGettingStartedTest")));

					response = client.post(request);
					System.out.println(response.getStatus());
					System.out.println(response.getData());

					//
					xRetorno = response.getStatus();



				}

			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("Errorrrrrr");

			} finally {
				
				try {

				//	response = client.post(request);

					// Verifica el código de estado de la respuesta
					if (xRetorno == 200) {
						System.out.println("El correo se envió correctamente");

					//	String idCliente = tblDctosService.ObtenerIdCliente(xIdLocal, xIdDcto);
					//	Integer idPeriodo = tblDctosService.ObtenerIdPeriodo(xIdLocal, xIdDcto, idCliente);
						int xIdEvento = 100;
						String xNombreEvento = "Envió email factura Servicio Acueducto";
						String xDataEnvio = " Fra# " + xIdDcto + "-" + xToAddress;
						String xDataRecibo = "Envio mail ok";
						int xEstadoEmailOk = 1;

						// Ingresamos el reporte del envío
					//	tblAgendaEventoLogService.ingresa(xIdLocal, idCliente, idPeriodo, xIdEvento, xNombreEvento, xDataEnvio, xDataRecibo, xEstadoEmailOk);

					} else {
						System.out.println("Hubo un problema al enviar el correo");

					}

				} catch (Exception e) {
					e.printStackTrace();
					System.out.println("Error al enviar el correo: " + e.getMessage());
				}			
				
			}
	    }
	    
	    
	    
		public int getxIdLocal() {
			return xIdLocal;
		}


		public void setxIdLocal(int xIdLocal) {
			this.xIdLocal = xIdLocal;
		}


		public String getxAsunto() {
			return xAsunto;
		}


		public void setxAsunto(String xAsunto) {
			this.xAsunto = xAsunto;
		}


		public String getxContenidoCorreo() {
			return xContenidoCorreo;
		}


		public void setxContenidoCorreo(String xContenidoCorreo) {
			this.xContenidoCorreo = xContenidoCorreo;
		}


		public String getxMailPathFile() {
			return xMailPathFile;
		}


		public void setxMailPathFile(String xMailPathFile) {
			this.xMailPathFile = xMailPathFile;
		}


		public int getxIdDcto() {
			return xIdDcto;
		}


		public void setxIdDcto(int xIdDcto) {
			this.xIdDcto = xIdDcto;
		}


		public String getxFileName() {
			return xFileName;
		}


		public void setxFileName(String xFileName) {
			this.xFileName = xFileName;
		}


		public String getxToAddress() {
			return xToAddress;
		}


		public void setxToAddress(String xToAddress) {
			this.xToAddress = xToAddress;
		}


		public String getxMailHtmlPart() {
			return xMailHtmlPart;
		}


		public void setxMailHtmlPart(String xMailHtmlPart) {
			this.xMailHtmlPart = xMailHtmlPart;
		}


		public String getxPathZippdfxml() {
			return xPathZippdfxml;
		}


		public void setxPathZippdfxml(String xPathZippdfxml) {
			this.xPathZippdfxml = xPathZippdfxml;
		}


		public String getxSistema() {
			return xSistema;
		}


		public void setxSistema(String xSistema) {
			this.xSistema = xSistema;
		}

	  

}
