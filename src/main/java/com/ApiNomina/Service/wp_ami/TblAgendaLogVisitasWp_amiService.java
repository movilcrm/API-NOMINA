package com.ApiNomina.Service.wp_ami;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Projection.TblAgendaLogVisitasDTO;
import com.ApiNomina.Repository.wp_ami.TblAgendaLogVisitasWp_amiRepo;

@Service
public class TblAgendaLogVisitasWp_amiService {
	
	@Autowired
	TblAgendaLogVisitasWp_amiRepo tblAgendaLogVisitasWp_amiRepo;
	
	public List<TblAgendaLogVisitasDTO>  listaOrdenFCH(int idLocal, int idTipoOrden, int idOrden){
		
		List<TblAgendaLogVisitasDTO> lista = tblAgendaLogVisitasWp_amiRepo.listaOrdenFCH(idLocal, idTipoOrden, idOrden);
		
		return lista;
	}

}
