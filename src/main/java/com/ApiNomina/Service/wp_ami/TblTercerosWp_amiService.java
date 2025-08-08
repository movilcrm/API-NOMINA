package com.ApiNomina.Service.wp_ami;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Projection.TblTercerosDTO;
import com.ApiNomina.Repository.wp_ami.TblTercerosWp_amiRepo;

@Service
public class TblTercerosWp_amiService {
	
	@Autowired
	TblTercerosWp_amiRepo tblTercerosWp_amiRepo;
	
	public List<TblTercerosDTO> listaTerceroFCH(int idtipotercero, int idlocal, String idcliente){
		
		List<TblTercerosDTO> lista = tblTercerosWp_amiRepo.listaTerceroFCH(idtipotercero, idlocal, idcliente);
		
		return lista;
		
	}

}
