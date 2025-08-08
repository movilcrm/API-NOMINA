package com.ApiNomina.Service.wp_ami;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Model.wp_ami.TblLocalesWp_ami;
import com.ApiNomina.Projection.TblLocalesDTO;
import com.ApiNomina.Repository.wp_ami.TblLocalesRepoWp_ami;

@Service
public class TblLocalesServiceWp_ami {
	
	@Autowired
	TblLocalesRepoWp_ami tblLocalesRepoWp_ami;
	
	
	public List<TblLocalesDTO>  ObtenerLocal(int idLocal, int idCaja){
		
		List<TblLocalesDTO> lista = tblLocalesRepoWp_ami.ObtenerLocal(idLocal, idCaja);
		
		return lista;
		
	}
	
	
	public List<TblLocalesDTO>  infoLocal(int idLocal){
		
		List<TblLocalesDTO> lista = tblLocalesRepoWp_ami.infoLocal(idLocal);
		
		return lista;
	}
	
	public String ObtenerEmail(int idLocal) {
		
		String email = tblLocalesRepoWp_ami.ObtenerEmail(idLocal);
		
		return email;
	}
	
	public String ObtenerRazonSocial(int idLocal) {
		
		String razonSocial = tblLocalesRepoWp_ami.ObtenerRazonSocial(idLocal);
		
		return razonSocial;
	}
	
	public List<TblLocalesDTO>  listaLocalFCH(int idLocal){
		
		List<TblLocalesDTO> lista = tblLocalesRepoWp_ami.listaLocalFCH(idLocal);
		
		return lista;
		
	}

}
