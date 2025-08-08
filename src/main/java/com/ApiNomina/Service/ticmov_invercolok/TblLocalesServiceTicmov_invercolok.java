package com.ApiNomina.Service.ticmov_invercolok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Model.ticmov_invercolok.TblLocalesTicmov_invercolok;
import com.ApiNomina.Projection.TblLocalesDTO;
import com.ApiNomina.Repository.ticmov_invercolok.TblLocalesRepoTicmov_invercolok;

@Service
public class TblLocalesServiceTicmov_invercolok {
	
	@Autowired
	TblLocalesRepoTicmov_invercolok tblLocalesRepoTicmov_invercolok;
	
	public List<TblLocalesDTO>  ObtenerLocal(int idLocal, int idCaja){
		
		List<TblLocalesDTO> lista = tblLocalesRepoTicmov_invercolok.ObtenerLocal(idLocal, idCaja);
		
		return lista;
		
	}
	
    public List<TblLocalesDTO>  infoLocal(int idLocal){
    	
    	List<TblLocalesDTO> lista = tblLocalesRepoTicmov_invercolok.infoLocal(idLocal);
    	
    	return lista;
    }
    
    
    public List<TblLocalesDTO>  listaResolucionFCH(int idLocal, int idTipoOrden, int idOrden){
    	
    	List<TblLocalesDTO> lista = tblLocalesRepoTicmov_invercolok.listaResolucionFCH(idLocal, idTipoOrden, idOrden);
    	
    	return lista;
    }

    
    public  String ObtenerEmail(int idLocal) {
    	
    	String email = tblLocalesRepoTicmov_invercolok.ObtenerEmail(idLocal);
    	
    	return email;
    }
    
    
    public String ObtenerRazonSocial(int idLocal) {
    	
    	String razonSocial = tblLocalesRepoTicmov_invercolok.ObtenerRazonSocial(idLocal);
    	
    	return razonSocial;
    }
    
    public List<TblLocalesDTO>  listaLocalFCH(int idLocal){
    	
    	List<TblLocalesDTO> lista = tblLocalesRepoTicmov_invercolok.listaLocalFCH(idLocal);
    	
    	return lista;
    	
    }
    
    
}
