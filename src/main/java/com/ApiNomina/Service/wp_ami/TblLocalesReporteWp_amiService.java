package com.ApiNomina.Service.wp_ami;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Projection.TblLocalesReporteDTO;
import com.ApiNomina.Repository.wp_ami.TblLocalesReporteWp_amiRepo;

@Service
public class TblLocalesReporteWp_amiService {
	
	@Autowired
	TblLocalesReporteWp_amiRepo tblLocalesReporteWp_amiRepo;

	
	public List<TblLocalesReporteDTO> findByIdLocalAndIdReporte(int idLocal,  int idReporte ){
		
		List<TblLocalesReporteDTO> lista = tblLocalesReporteWp_amiRepo.findByIdLocalAndIdReporte(idLocal, idReporte);
		
		return lista;
	}
}
