package com.ApiNomina.Service.ticmov_invercolok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Projection.TblLocalesReporteDTO;
import com.ApiNomina.Repository.ticmov_invercolok.TblLocalesReporteTicmov_invercolokRepo;

@Service
public class TblLocalesReporteTicmov_invercolokService {
	
	@Autowired
	TblLocalesReporteTicmov_invercolokRepo tblLocalesReporteTicmov_invercolokRepo;
	
	public List<TblLocalesReporteDTO> findByIdLocalAndIdReporte(int idLocal,  int idReporte ){
		
		List<TblLocalesReporteDTO> lista = tblLocalesReporteTicmov_invercolokRepo.findByIdLocalAndIdReporte(idLocal, idReporte);
		
		return lista;
	}

}
