package com.ApiNomina;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ApiNomina.Repository.dbaquamovil.TblDctosRepoDbaquamovil;
import com.ApiNomina.Repository.ticmov_invercolok.TblDctosRepoTicmov_invercolok;
import com.ApiNomina.Repository.wp_ami.TblDctosRepoWp_ami;

@Component
public class ApiDBTask implements Runnable {
	
	Thread hilo;

    private int idLocal;
    private int idTipoOrden;
    private int indicador;
    private int idDcto;
    private String cufe;
    private String qr;
    private String zip;
    private int envioFE;
    private String xSistema;
    


	@Autowired
	TblDctosRepoDbaquamovil tblDctosRepoDbaquamovil;
	
	@Autowired
	TblDctosRepoTicmov_invercolok tblDctosRepoTicmov_invercolok;
	
	@Autowired
	TblDctosRepoWp_ami tblDctosRepoWp_ami;
    
    @Override
    public void run() {

        //
        System.out.println("iniciando ApiDBTask.");

        try {
        	
        	//REDIRECCION BASE DE DATOS 
			 switch (xSistema.toLowerCase()) {
	         case "marketing":	        	 
	        	 System.out.println("Ingresò a marketing");
	        	 tblDctosRepoDbaquamovil.actualizaFE(getEnvioFE(), getCufe(), getQr(), getIdLocal(), getIdTipoOrden(), getIndicador(), getIdDcto());       	 	        	 
	        	 
	             break;
	         case "webcomercial":	        	 	        	 
	        	 System.out.println("Ingresò a webcomercial");
	        	 tblDctosRepoTicmov_invercolok.actualizaFE(getEnvioFE(), getCufe(), getQr(), getIdLocal(), getIdTipoOrden(), getIndicador(), getIdDcto()); 

	             break;
	         case "webpos":	        	 	   
	        	 System.out.println("Ingresò a webpos");
	        	 tblDctosRepoWp_ami.actualizaFE(getEnvioFE(), getCufe(), getQr(), getIdLocal(), getIdTipoOrden(), getIndicador(), getIdDcto());
	            
	             break;
	         default:
	             System.err.println("Sistema desconocido: " + xSistema);
	           }

        	System.out.println("Se actualiza DB");

        } catch (Exception ex) {
        } finally {

            //
            System.out.println("ApiDBTask terminado.");

        }
    }

    public int getIdLocal() {
        return idLocal;
    }

    public void setIdLocal(int idLocal) {
        this.idLocal = idLocal;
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

    public int getIdDcto() {
        return idDcto;
    }

    public void setIdDcto(int idDcto) {
        this.idDcto = idDcto;
    }

    public String getCufe() {
        return cufe;
    }

    public void setCufe(String cufe) {
        this.cufe = cufe;
    }

    public String getQr() {
        return qr;
    }

    public void setQr(String qr) {
        this.qr = qr;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public int getEnvioFE() {
        return envioFE;
    }

    public void setEnvioFE(int envioFE) {
        this.envioFE = envioFE;
    }
    
    public String getxSistema() {
		return xSistema;
	}

	public void setxSistema(String xSistema) {
		this.xSistema = xSistema;
	}

}
