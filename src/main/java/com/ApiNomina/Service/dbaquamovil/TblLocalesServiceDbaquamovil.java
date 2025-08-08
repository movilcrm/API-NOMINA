package com.ApiNomina.Service.dbaquamovil;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Model.dbaquamovil.TblLocalesDbaquamovil;
import com.ApiNomina.Projection.TblLocalesDTO;
import com.ApiNomina.Repository.dbaquamovil.TblLocalesRepoDbaquamovil;

@Service
public class TblLocalesServiceDbaquamovil {
	
	@Autowired
	TblLocalesRepoDbaquamovil tblLocalesRepoDbaquamovil;
	
	public List<TblLocalesDTO>  ObtenerLocal(int idLocal, int idCaja){
		
		List<TblLocalesDTO> lista = tblLocalesRepoDbaquamovil.ObtenerLocal(idLocal, idCaja);
		
		return lista;
	}
	
	public Integer  ObtenerIdApiFinancia(int idLocal) {
		
		Integer apiFinancia = tblLocalesRepoDbaquamovil.ObtenerIdApiFinancia(idLocal);
		
		return apiFinancia;
	}
	
	public String ObtenerEmail(int idLocal) {
		
		String email = tblLocalesRepoDbaquamovil.ObtenerEmail(idLocal);
		
		return email;
		
	}
	
	public List<TblLocalesDTO>  listaLocalFCH(int idLocal){
		
		
		List<TblLocalesDTO> lista = tblLocalesRepoDbaquamovil.listaLocalFCH(idLocal);
		
		return lista;
	}

}
