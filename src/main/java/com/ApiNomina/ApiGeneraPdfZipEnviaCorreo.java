package com.ApiNomina;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.ApiNomina.Projection.TblAgendaLogVisitasDTO;
import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Projection.TblDctosDTO1;
import com.ApiNomina.Projection.TblLocalesDTO;
import com.ApiNomina.Projection.TblLocalesReporteDTO;
import com.ApiNomina.Projection.TblTercerosDTO;
import com.ApiNomina.Repository.ticmov_invercolok.TblDctosRepoTicmov_invercolok;
import com.ApiNomina.Repository.wp_ami.TblDctosRepoWp_ami;
import com.ApiNomina.Service.dbaquamovil.TblDctosServiceDbaquamovil;
import com.ApiNomina.Service.ticmov_invercolok.TblAgendaLogVisitasTicmov_invercolokService;
import com.ApiNomina.Service.ticmov_invercolok.TblDctosServiceTicmov_invercolok;
import com.ApiNomina.Service.ticmov_invercolok.TblLocalesReporteTicmov_invercolokService;
import com.ApiNomina.Service.ticmov_invercolok.TblLocalesServiceTicmov_invercolok;
import com.ApiNomina.Service.ticmov_invercolok.TblTercerosTicmov_invercolokService;
import com.ApiNomina.Service.wp_ami.TblAgendaLogVisitasWp_amiService;
import com.ApiNomina.Service.wp_ami.TblDctosServiceWp_ami;
import com.ApiNomina.Service.wp_ami.TblLocalesReporteWp_amiService;
import com.ApiNomina.Service.wp_ami.TblLocalesServiceWp_ami;
import com.ApiNomina.Service.wp_ami.TblTercerosWp_amiService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.ApiNomina.Utilidades.GeneradorZip;
import com.ApiNomina.ServiceApi.ReporteSmsServiceApi;
import com.ApiNomina.Model.Reportes.ReportesDTO;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Component
public class ApiGeneraPdfZipEnviaCorreo implements Runnable {
	
	//
    Thread hilo;

    //
    private Integer idLocal;
    private int idTipoOrden;
    private int indicador;
    private int idDcto;
    private String qr;
    private String pathQr;
    private String pathZip;
    private String charSeparator;
    private String zip;
    private String xSistema;
    private String xFileGeneral;
    private String pathReport;
    private String pathImagen;
    private int idReporte;


    @Autowired
    private ApplicationContext applicationContext;
    
	@Autowired
    TblDctosServiceDbaquamovil tblDctosServiceDbaquamovil;
	
	@Autowired
	TblDctosServiceTicmov_invercolok tblDctosServiceTicmov_invercolok;
	
	@Autowired
	TblDctosServiceWp_ami tblDctosServiceWp_ami;
	
	@Autowired
	TblLocalesReporteTicmov_invercolokService tblLocalesReporteTicmov_invercolokService;
	
	@Autowired
	TblLocalesReporteWp_amiService tblLocalesReporteWp_amiService;
	
	@Autowired
	ReporteSmsServiceApi reporteSmsServiceApi;
	
	@Autowired
	TblLocalesServiceTicmov_invercolok tblLocalesServiceTicmov_invercolok;
	
	@Autowired
	TblLocalesServiceWp_ami tblLocalesServiceWp_ami;
	
	@Autowired
	TblAgendaLogVisitasTicmov_invercolokService tblAgendaLogVisitasTicmov_invercolokService;
	
	@Autowired
	TblAgendaLogVisitasWp_amiService tblAgendaLogVisitasWp_amiService;
	
	@Autowired
	TblTercerosTicmov_invercolokService tblTercerosTicmov_invercolokService;
	
	@Autowired
	TblTercerosWp_amiService tblTercerosWp_amiService;
	
	@Autowired
	TblDctosRepoTicmov_invercolok tblDctosRepoTicmov_invercolok;
	
	@Autowired
	TblDctosRepoWp_ami tblDctosRepoWp_ami;
    
    @Override
    public void run() {

        System.out.println("ApiFEGeneradorQR iniciando.");
        
        System.out.println("getIdLocal(): " + getIdLocal());
        System.out.println("getIdTipoOrden(): " + getIdTipoOrden());
        System.out.println("getIndicador(): " + getIndicador());
        System.out.println("getIdDcto(): " + getIdDcto());
        System.out.println("xSistema: " + xSistema);
        System.out.println("getxSistema(): " + getxSistema());
        
        try {
        	
        	
        	String xPathQr = "";
        	
        	 String xLogo = pathImagen + getIdLocal() + "_logo_factura.jpg";
        	 String xSoftware = "Software Mobile-Tic";
        	 int xIdTipoTeceroCliente = 1;
        	 String xDocOriginal = "ORIGINAL";
        	
        	
        	List<TblLocalesReporteDTO> xLocalReporte = null;
        	Integer xIdOrden = 0;
        	List<TblLocalesDTO> local = null;
        	List<TblAgendaLogVisitasDTO> xAgendaLog = null;
        	List<TblDctosDTO1> xDcto = null;
        	List<TblDctosDTO> lista = null;
        	
        	String xPathPDF = "";
        	String xPathXML = "";
        	String xPathZippdfxml = "";
        	
        	//REDIRECCION BASE DE DATOS 
		      switch (xSistema.toLowerCase()) {
              case "marketing":	  	        	 
        	    System.out.println("Ingresò a marketing");
        	 
                break;
              case "webcomercial":	  	        	 	        	 
        	    System.out.println("Ingresò a webcomercial");		  	        	 
        	    xLocalReporte = tblLocalesReporteTicmov_invercolokService.findByIdLocalAndIdReporte(idLocal, idReporte);
        	    xIdOrden = tblDctosServiceTicmov_invercolok.listaUnDctoIdOrden(idLocal, idTipoOrden, idDcto, indicador);
        	    local = tblLocalesServiceTicmov_invercolok.infoLocal(idLocal);
        	    xAgendaLog = tblAgendaLogVisitasTicmov_invercolokService.listaOrdenFCH(idLocal, idTipoOrden, xIdOrden);
        	    xDcto = tblDctosServiceTicmov_invercolok.listaUnDctoFCH1(idLocal, idTipoOrden, xIdOrden);
        	    lista = tblDctosServiceTicmov_invercolok.detallaUnPedidoCopia(idTipoOrden, xIdOrden, idLocal);        	    
        	    
        	    xPathQr = xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".png" ;
        	    xPathPDF = xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "BDMailFactura" + getCharSeparator() + getIdLocal() +  getCharSeparator();
        	    xPathXML = xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal() +  getCharSeparator();
        	    xPathZippdfxml = xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "zippdfxml" + getCharSeparator() + getIdLocal() +  getCharSeparator();
                
                break;
              case "webpos":  	        	 	   
        	    System.out.println("Ingresò a webpos");	  	        	 
        	    xLocalReporte = tblLocalesReporteWp_amiService.findByIdLocalAndIdReporte(idLocal, idReporte);
        	    xIdOrden = tblDctosServiceWp_ami.listaUnDctoIdOrden(idLocal, idTipoOrden, idDcto, indicador);
        	    local = tblLocalesServiceWp_ami.infoLocal(idLocal);
        	    xAgendaLog = tblAgendaLogVisitasWp_amiService.listaOrdenFCH(idLocal, idTipoOrden, xIdOrden);
        	    xDcto = tblDctosServiceWp_ami.listaUnDctoFCH1(idLocal, idTipoOrden, xIdOrden);
        	    lista = tblDctosServiceWp_ami.detallaUnPedidoCopia(idTipoOrden, xIdOrden, idLocal);
        	    
        	    xPathQr = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".png" ;
        	    xPathPDF = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "BDMailFactura" + getCharSeparator() + getIdLocal() +  getCharSeparator();
        	    xPathXML = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal() +  getCharSeparator();
        	    xPathZippdfxml = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "zippdfxml" + getCharSeparator() + getIdLocal() +  getCharSeparator();
        	    
                break;
              default:
                System.err.println("Sistema desconocido: " + xSistema);
                }

		      System.out.println("xPathQr es : " + xPathQr);
		      System.out.println("xDcto es : " + xDcto);
		      System.out.println("lista es : " + lista);

		     
    
		      final String[] xFileNameReporte = new String[1];
            
            for(TblLocalesReporteDTO rep : xLocalReporte) {           	
            	xFileNameReporte[0] = rep.getFileName();
            	
            }
            
            
            //LOCAL
            final String[] xPathReport = new String[1];
            String xRegimen = "";
            String TextoLegal = "";
            String nombreLocal = "";
            String razonSocial = "";
            String telefono = "";
            String nit = "";
            String email = "";
            String direccion= "";
            String ciudad = "";
            Integer xIdRteCree = 0;
            String txtFactura = "";
            String nitNE = "";
            String textoEmail = "";
           
            
            for(TblLocalesDTO L : local){ 
            	
            	xRegimen = L.getRegimen();
            	TextoLegal = L.getTxtLegal();
            	nombreLocal = L.getNombreLocal();
            	razonSocial = L.getRazonSocial();
            	telefono = L.getTelefono();
            	nit = L.getNit();
            	email = L.getEmail();
            	direccion = L.getDireccion();
            	ciudad = L.getCiudad();
            	xIdRteCree = L.getIdRteCree();
            	txtFactura = L.getTxtFactura();
            	xPathReport[0] = L.getPathReport() + getCharSeparator() +  "apife" + getCharSeparator();
            	nitNE = L.getNitNE();
            	textoEmail = L.getTextoEmail();
            }
            
            String strDireccionCiudad = direccion + " " + ciudad + " " + telefono;
            
            
            
            
            
            Map<String, Object> params = new HashMap<>();
            
            // Local
            params.put("idLocal", idLocal);
            params.put("p_logo", xLogo);
            params.put("p_regimen", xRegimen);
            params.put("p_pathReport", pathReport);
            params.put("p_pathImagen", pathImagen);
            params.put("p_txtLegal", TextoLegal);
            
            String xTextoLegal = "SOMOS RESPONSABLES DE RETENCION EN LA FUENTE";
            params.put("p_textoLegal", xTextoLegal);
            
            params.put("p_nombreLocal", nombreLocal);
            params.put("p_razonSocial", razonSocial);
            params.put("p_telefono", telefono);
            params.put("p_nit", nit);
            params.put("p_email", email);
            params.put("p_direccion", strDireccionCiudad);
            params.put("p_software", xSoftware);
            params.put("p_textoActividadEconomica", " Actividad Econ�mica " + xIdRteCree);
            
            
            List<TblLocalesDTO> xLocalCaja =  tblLocalesServiceTicmov_invercolok.listaResolucionFCH(idLocal, idTipoOrden, xIdOrden);
            
            String rango = "";
            String textoRango = "";
            String prefijo = "";
            String resolucion = "";
            for(TblLocalesDTO localCaja : xLocalCaja) {
            	
            	rango = localCaja.getRango();
            	textoRango = localCaja.getTextorango();
            	prefijo = localCaja.getPrefijo();
            	resolucion = localCaja.getResolucion();
            	
            }
 
            String xRango = rango + " " + textoRango;
            String xTextoFactura = txtFactura + " "+ prefijo;
            String xResolucion = resolucion;

            
            Integer idLocalTercero = 0;
            String idCliente = ""; 
            String HoraTx = "";
            for(TblAgendaLogVisitasDTO log : xAgendaLog) {
            	
            	idLocalTercero = log.getIdlocaltercero();
            	idCliente = log.getIdcliente();
            	HoraTx = log.getHoratx();
            	
            }
            
            
            List<TblTercerosDTO> xTercero = null;
            
            if (xAgendaLog !=null) {
            	
            	//REDIRECCION BASE DE DATOS 
  		      switch (xSistema.toLowerCase()) {
                case "marketing":	  	        	 
          	    System.out.println("Ingresò a marketing");
          	 
                  break;
                case "webcomercial":	  	        	 	        	 
          	    System.out.println("Ingresò a webcomercial xAgendaLog");		  	        	 
          	    xTercero =  tblTercerosTicmov_invercolokService.listaTerceroFCH(xIdTipoTeceroCliente, idLocal, idCliente);
          	    
                  break;
                case "webpos":  	        	 	   
          	    System.out.println("Ingresò a webpos xAgendaLog");	  	
          	    xTercero =  tblTercerosWp_amiService.listaTerceroFCH(xIdTipoTeceroCliente, idLocal, idCliente);
              
                  break;
                default:
                  System.err.println("Sistema desconocido: " + xSistema);
                  }
            	
            } 
            
            String DireccionTercero = "";
            String TelefonoFijo = "";
            String CiudadTercero = "";
            String EmailTercero = "";
            for(TblTercerosDTO tercero : xTercero) {
            	
            	DireccionTercero = tercero.getDirecciontercero();
            	TelefonoFijo = tercero.getTelefonofijo();
            	CiudadTercero = tercero.getCiudadtercero();
            	EmailTercero = tercero.getEmail();
            }
            
            
            
            
         // Tercero
            params.put("p_idTercero", idCliente);
            params.put("p_direccionTercero", DireccionTercero);
            params.put("p_telefonoFijo", "TEL: "+ TelefonoFijo);
            params.put("p_ciudadTercero", CiudadTercero);
            params.put("p_emailTercero", EmailTercero);
            
            

            Integer xIdDcto = 0;
            String OrdenCompra = "";
            String NombreTercero = "";
            Integer diasPlazo = 0;
            Integer idTipoNegocio = 0;
            String Observacion = "";
            String fechaDcto = "";
            String NombreVendedor = "";
            Double VrBase = 0.0;
            Double VrDescuento = 0.0;
            Double VrIva = 0.0;
            Double VrRteFuente = 0.0;
            Double VrImpoconsumo = 0.0;
            Double VrRteIva = 0.0;
            Double VrRteIca = 0.0;
            Double VrRteCree = 0.0;
            String Cufe = "";
            for(TblDctosDTO1 dcto : xDcto) {
            	
            	xIdDcto = dcto.getIddcto();
            	OrdenCompra = dcto.getOrdencompra();
            	NombreTercero = dcto.getNombretercero();
            	diasPlazo = dcto.getDiasplazo();
            	idTipoNegocio = dcto.getIdtiponegocio();
            	Observacion = dcto.getObservacion();
            	fechaDcto = dcto.getFechadcto();
            	NombreVendedor = dcto.getNombrevendedor();
            	VrBase = dcto.getVrbase();
            	VrDescuento = dcto.getVrdescuento();
            	VrIva = dcto.getVriva();
            	VrRteFuente = dcto.getVrrtefuente();
            	VrImpoconsumo = dcto.getVrimpoconsumo();
            	VrRteIva = dcto.getVrrteiva();
            	VrRteIca = dcto.getVrrteica();
            	Cufe = dcto.getCufe();
            }

            xTextoFactura = xTextoFactura + " " + xIdDcto;
            String xOrdenCompra = OrdenCompra;
            
            
           String FormaPagoTexto = "";
            
            DecimalFormat df0 = new DecimalFormat("###,###,###,###");
   		    if (diasPlazo == 0) {

   		    	FormaPagoTexto = "CONTADO " + df0.format(diasPlazo)+ " DIAS";

   	        } else if (idTipoNegocio == 2) {

   	        	FormaPagoTexto = "CREDITO " + df0.format(diasPlazo) + " DIAS";

   	        } else {

   	        	FormaPagoTexto = "CONTADO " + df0.format(diasPlazo) + " DIAS";
   	        }
   		    
   		    System.out.println("fechaDcto es : " + fechaDcto);
   			LocalDateTime xFecha= LocalDateTime.now().withYear(Integer.parseInt(fechaDcto.substring(0, 4)))
					.withMonth(Integer.parseInt(fechaDcto.substring(5, 7)))
					.withDayOfMonth(Integer.parseInt(fechaDcto.substring(8, 10)))
					.withMinute(0)
					.withSecond(0)
					.withHour(0)
					.withNano(0);

                 xFecha=xFecha.plusDays(diasPlazo);
                 xFecha.toString().substring(0, 10);
                 
                 
                 
              Double VrFactura = VrBase
            		            + VrIva
            		            + VrImpoconsumo
            		            - VrRteFuente
            		            - VrRteIva
            		            - VrRteIca;
              
              Double vrFacturaSubtotal = VrBase
  		                                + VrIva
  		                                + VrImpoconsumo;
              
            		  		    
   		    

            //
            params.put("p_resolucion", xResolucion + " " + xRango);
            params.put("p_nombreTercero", NombreTercero);
            params.put("p_localTercero", idLocal.toString());
            params.put("p_textoFactura", xTextoFactura);
            params.put("p_formaPago", FormaPagoTexto);
            params.put("p_observacion", "HORA " + HoraTx + " " + Observacion);
            params.put("p_fechaVencimiento", "VENCIMIENTO " +  xFecha);
            params.put("p_fechaOrden", "FECHA "+ fechaDcto);
            params.put("p_nombreVendedor", "ASESOR "+ NombreVendedor);
            params.put("p_vrVentaSinIva", VrBase);
            params.put("p_vrDescuento", VrDescuento);
            params.put("p_vrIva", VrIva);
            params.put("p_vrRteFuente", VrRteFuente);
            params.put("p_vrImpoconsumo", VrImpoconsumo);
            params.put("p_vrFactura", VrFactura );
            params.put("p_vrSubTotal", VrBase + VrDescuento);
            params.put("p_vrRteIva", VrRteIva);
            params.put("p_vrRteCree", VrRteCree);
            params.put("p_vrFacturaSubtotal", vrFacturaSubtotal);
            params.put("p_pagina", "");
            params.put("p_ipServidor", "");
            params.put("p_puerto", "");
            params.put("p_ordenCompra", xOrdenCompra);
            

            params.put("p_Qr", xPathQr);
            params.put("p_Cufe", Cufe);                       
            params.put("p_historiaCxC", " SALDO #FRAS " + 0 + " VR.SALDO " + 0);            
            params.put("p_ivaDiscriminado", VrIva.toString());            
            params.put("p_docCopia", xDocOriginal);
            
            
            String xCodigoTipoDcto = "";
            
            if(idTipoOrden == 9) {            	
            	xCodigoTipoDcto = "01";
            	
            }else {            	
            	xCodigoTipoDcto = "91";
            }
            
            
            String xAsunto = nitNE + ";" + nombreLocal + ";" + prefijo + idDcto + ";" + xCodigoTipoDcto + ";" + nombreLocal;
            String textPart = "";
            
            
            JRDataSource dataSource = new JRBeanCollectionDataSource(lista);
            
            GeneradorZip generadorZip = new GeneradorZip();
                        
            final Integer finalIdDcto = idDcto;
            String formato = "PDF";
            final String finalxPathPDF = xPathPDF;
            final String finalxPathXML = xPathXML;
            final String finalPathFile = xPathPDF + finalIdDcto + ".pdf";
            final String finalFileName = finalIdDcto + ".pdf";
            final String finalXMensaje = "FACTURA GENERADA";

            System.out.println("xFileNameReporte[0] es  " + xFileNameReporte[0]);
            System.out.println("xPathReport[0] es  " + xPathReport[0]);
            System.out.println("finalxPathPDF es  " + finalxPathPDF);
            System.out.println("finalxPathXML es  " + finalxPathXML);
            System.out.println("finalIdDcto es  " + finalIdDcto);
            System.out.println("dataSource es  " + dataSource);
            
            
            
         // 1. Crear el hilo que genera el reporte y el zip
            Thread hiloReporteZip = new Thread(() -> {
                try {
                    System.out.println("Creando reporte para idDcto =" + idDcto);

                    // 1. Generar el reporte
                    reporteSmsServiceApi.ReporteEnCarpeta(params, dataSource, formato, xFileNameReporte[0], xPathReport[0], finalxPathPDF, finalxPathXML, finalIdDcto);
                    System.out.println("Reporte creado para idDcto=" + idDcto);

                    // 2. Agregar PDF al ZIP 
                    System.out.println("Agregando PDF a zip para idDcto=" + finalIdDcto);
                    generadorZip.AgregarPdfAZip(idLocal, xSistema, finalIdDcto, xFileGeneral);
                    System.out.println("PDF agregado a zip para idDcto =" + finalIdDcto);

                } catch (Exception e) {
                    System.err.println(">>> Error en el hilo de reporte y zip para idDcto=" + finalIdDcto);
                    e.printStackTrace();
                }
            });
            
            hiloReporteZip.start();
            
            try {
                hiloReporteZip.join(); // Espera a que termine la creación del reporte y el ZIP
                System.out.println("Reporte y ZIP finalizados para idDcto=" + finalIdDcto);
                
                // 3. Enviar correo 
                ApiEnviaCorreoTask correoTask = applicationContext.getBean(ApiEnviaCorreoTask.class);

                correoTask.setxIdLocal(idLocal);
                correoTask.setxAsunto(xAsunto);
                correoTask.setxContenidoCorreo(textPart);
                correoTask.setxMailPathFile(finalPathFile); 
                correoTask.setxIdDcto(finalIdDcto);
                correoTask.setxFileName(finalFileName);
                correoTask.setxToAddress(EmailTercero); 
               // correoTask.setxToAddress("arcoesteb@live.com"); 
                correoTask.setxMailHtmlPart(textoEmail);
                correoTask.setxPathZippdfxml(xPathZippdfxml);
                correoTask.setxSistema(xSistema);

                new Thread(correoTask).start(); 

            } catch (InterruptedException e) {
                System.err.println("Error esperando la finalización del hilo de reporte y zip");
                e.printStackTrace();
            }
            
            
            
    		//REDIRECCION BASE DE DATOS 
		      switch (xSistema.toLowerCase()) {
              case "marketing":	  	        	 
        	    System.out.println("Ingresò a marketing");
        	     
                break;
              case "webcomercial":	  	        	 	        	 
        	    System.out.println("Ingresò a webcomercial xAgendaLog");		  	        	 
        	    tblDctosRepoTicmov_invercolok.actualizaFeEnvioCorreo(idLocal, finalIdDcto);
        	  
                break;
              case "webpos":  	        	 	   
        	    System.out.println("Ingresò a webpos xAgendaLog");	  	
        	    tblDctosRepoWp_ami.actualizaFeEnvioCorreo(idLocal, finalIdDcto);
            
                break;
              default:
                System.err.println("Sistema desconocido: " + xSistema);
                }
            

		      System.out.println("->->->->-> PROCESO FINALIZADO CORRECTAMENTE <-<-<-<-<-.");


		      
            


            } catch (Exception ex) {
                ex.printStackTrace();
            } finally {
                System.out.println("ApiGeneraPdfZipEnviaCorreo terminado.");
            }

    }



    public Integer getIdLocal() {
        return idLocal;
    }

    public void setIdLocal(Integer idLocal) {
        this.idLocal = idLocal;
    }

    public int getIdDcto() {
        return idDcto;
    }

    public void setIdDcto(int idDcto) {
        this.idDcto = idDcto;
    }

    public String getQr() {
        return qr;
    }

    public void setQr(String qr) {
        this.qr = qr;
    }

    public int getIdTipoOrden() {
        return idTipoOrden;
    }

    public void setIdTipoOrden(int idTipoOrden) {
        this.idTipoOrden = idTipoOrden;
    }

    public int getIndicador() {
        return indicador;
    }

    public void setIndicador(int indicador) {
        this.indicador = indicador;
    }

    public void setPathZip(String pathZip) {
        this.pathZip = pathZip;
    }

    public String getPathQr() {
        return pathQr;
    }

    public void setPathQr(String pathQr) {
        this.pathQr = pathQr;
    }

    public String getPathZip() {
        return pathZip;
    }

    public String getCharSeparator() {
        return charSeparator;
    }

    public void setCharSeparator(String charSeparator) {
        this.charSeparator = charSeparator;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }
    
    public String getxSistema() {
		return xSistema;
	}

	public void setxSistema(String xSistema) {
		this.xSistema = xSistema;
	}
	
	public String getxFileGeneral() {
		return xFileGeneral;
	}

	public void setxFileGeneral(String xFileGeneral) {
		this.xFileGeneral = xFileGeneral;
	}
	
	public String getPathReport() {
		return pathReport;
	}

	public void setPathReport(String pathReport) {
		this.pathReport = pathReport;
	}

	public String getPathImagen() {
		return pathImagen;
	}

	public void setPathImagen(String pathImagen) {
		this.pathImagen = pathImagen;
	}
	
	public int getIdReporte() {
		return idReporte;
	}

	public void setIdReporte(int idReporte) {
		this.idReporte = idReporte;
	}

}
