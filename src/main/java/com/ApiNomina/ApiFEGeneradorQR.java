package com.ApiNomina;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Hashtable;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Service.dbaquamovil.TblDctosServiceDbaquamovil;
import com.ApiNomina.Service.ticmov_invercolok.TblDctosServiceTicmov_invercolok;
import com.ApiNomina.Service.wp_ami.TblDctosServiceWp_ami;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

@Component
public class ApiFEGeneradorQR implements Runnable  {
	
	//
    Thread hilo;

    //
    private int idLocal;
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


	@Autowired
    TblDctosServiceDbaquamovil tblDctosServiceDbaquamovil;
	
	@Autowired
	TblDctosServiceTicmov_invercolok tblDctosServiceTicmov_invercolok;
	
	@Autowired
	TblDctosServiceWp_ami tblDctosServiceWp_ami;
    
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
        	
        	
        	String filePath = "";
        	String directoryPath = "";
        	String filePathZip = "";
        	String directoryPathZip = "";
        	
        	
        	List<TblDctosDTO> unDcto = null;
        	
        	//REDIRECCION BASE DE DATOS 
		      switch (xSistema.toLowerCase()) {
              case "marketing":	  	        	 
        	    System.out.println("Ingresò a marketing");
        	    unDcto = tblDctosServiceDbaquamovil.listaUnDcto(getIdLocal(), getIdTipoOrden(), getIndicador(), getIdDcto());
        	    
        	    filePath = xFileGeneral + getCharSeparator() + "aquamovil" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".png" ;
        	    directoryPath = xFileGeneral + getCharSeparator() + "aquamovil" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal();
        	    filePathZip = xFileGeneral + getCharSeparator() + "aquamovil" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".xml" ;
        	    directoryPathZip =  xFileGeneral + getCharSeparator() + "aquamovil" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal();
        	 
                break;
              case "webcomercial":	  	        	 	        	 
        	    System.out.println("Ingresò a webcomercial");		  	        	 
        	    unDcto = tblDctosServiceTicmov_invercolok.listaUnDcto(getIdLocal(), getIdTipoOrden(), getIndicador(), getIdDcto());
        	    
        	    filePath = xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".png" ;
        	    directoryPath = xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal();
        	    filePathZip =  xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".xml" ;
        	    directoryPathZip = xFileGeneral + getCharSeparator() + "webcomercial" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal();
                
                break;
              case "webpos":  	        	 	   
        	    System.out.println("Ingresò a webpos");	  	        	 
        	    unDcto = tblDctosServiceWp_ami.listaUnDcto(getIdLocal(), getIdTipoOrden(), getIndicador(), getIdDcto());
        	    
        	    filePath = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".png" ;
        	    directoryPath = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "qr" + getCharSeparator() + getIdLocal();
        	    filePathZip = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal() +  getCharSeparator() + getIdDcto() + ".xml" ;
        	    directoryPathZip = xFileGeneral + getCharSeparator() + "webpos" + getCharSeparator() + "zip" + getCharSeparator() + getIdLocal();
            
                break;
              default:
                System.err.println("Sistema desconocido: " + xSistema);
                }
		      
		      
		      
		      System.out.println("filePath es : " + filePath);
		      System.out.println("directoryPath es : " + directoryPath);
		      System.out.println("filePathZip es : " + filePathZip);
		      System.out.println("directoryPathZip es : " + directoryPathZip);
		      
		     
            //
            String qrCodeText = "";
            String zipText = getZip();
            
            for(TblDctosDTO dcto : unDcto) {           	
            	qrCodeText = dcto.getQr();
            	
            }
            

            System.out.println("qrCodeText " + qrCodeText);
            //System.out.println("zipText " + zipText);

            //
            int size = 400;

            //
            String fileType = "png";

            File qrFile = new File(filePath);
            File qrDirectory = new File(directoryPath);
            if (!qrDirectory.isDirectory()) {
                qrDirectory.mkdirs();
            }
            createQRImage(qrFile, qrCodeText, size, fileType);
            System.out.println("DONE");

            //generarZip
            byte[] decodedBytes = Base64.getDecoder().decode(zipText);
            String decodedString = new String(decodedBytes);
            StringBuilder sb = new StringBuilder();

            //sb.append(zipText);
            sb.append(decodedString);
            File zipFile = new File(filePathZip);

            File zipDirectory = new File(directoryPathZip);
            if (!zipDirectory.isDirectory()) {
                zipDirectory.mkdirs();
            }
            
            try (FileOutputStream fos = new FileOutputStream(filePathZip)) {

                byte[] mybytes = decodedString.getBytes();

                fos.write(mybytes);
            }

            setPathZip(filePathZip);
        } catch (WriterException ex) {
        	 ex.printStackTrace();
        } catch (IOException ex) {
        	ex.printStackTrace();
        } catch (Exception ex) {
        	 ex.printStackTrace();
        } finally {

            //
            System.out.println("ApiFEGeneradorQR terminado.");

        }

    }

    //
    private static void createQRImage(File qrFile, String qrCodeText, int size,
            String fileType) throws WriterException, IOException {

        // Create the ByteMatrix for the QR-Code that encodes the given String
        Hashtable hintMap = new Hashtable();

        hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);

        QRCodeWriter qrCodeWriter = new QRCodeWriter();

        BitMatrix byteMatrix = qrCodeWriter.encode(qrCodeText,
                BarcodeFormat.QR_CODE, size, size, hintMap);

        // Make the BufferedImage that are to hold the QRCode
        int matrixWidth = byteMatrix.getWidth();

        BufferedImage image = new BufferedImage(matrixWidth, matrixWidth,
                BufferedImage.TYPE_INT_RGB);

        image.createGraphics();

        Graphics2D graphics = (Graphics2D) image.getGraphics();

        graphics.setColor(Color.WHITE);

        graphics.fillRect(0, 0, matrixWidth, matrixWidth);

        // Paint and save the image using the ByteMatrix
        graphics.setColor(Color.BLACK);

        for (int i = 0; i < matrixWidth; i++) {

            for (int j = 0; j < matrixWidth; j++) {

                if (byteMatrix.get(i, j)) {

                    graphics.fillRect(i, j, 1, 1);

                }
            }
        }

        ImageIO.write(image, fileType, qrFile);

    }

    public int getIdLocal() {
        return idLocal;
    }

    public void setIdLocal(int idLocal) {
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

}
