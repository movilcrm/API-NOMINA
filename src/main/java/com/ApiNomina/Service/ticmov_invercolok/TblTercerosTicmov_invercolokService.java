package com.ApiNomina.Service.ticmov_invercolok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Projection.TblTercerosDTO;
import com.ApiNomina.Repository.ticmov_invercolok.TblTercerosTicmov_invercolokRepo;

@Service
public class TblTercerosTicmov_invercolokService {
	
	@Autowired
	TblTercerosTicmov_invercolokRepo tblTercerosTicmov_invercolokRepo;
	
	public List<TblTercerosDTO> listaTerceroFCH(int idtipotercero, int idlocal, String idcliente){
		
		List<TblTercerosDTO> lista = tblTercerosTicmov_invercolokRepo.listaTerceroFCH(idtipotercero, idlocal, idcliente);
		
		return lista;
		
	}

}
