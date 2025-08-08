package com.ApiNomina.Service.ticmov_invercolok;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Repository.ticmov_invercolok.TblContableRetencionRepo;

@Service
public class TblContableRetencionService {
	
	@Autowired
	TblContableRetencionRepo tblContableRetencionRepo;
	
	public Double traePorcentaje (int idConcepto) {
		
		Double porcentaje = tblContableRetencionRepo.traePorcentaje(idConcepto);
		
		return porcentaje;
		
	}

}
