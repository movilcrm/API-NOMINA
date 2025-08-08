package com.ApiNomina.Service.ticmov_invercolok;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Projection.TblDctosDTO1;
import com.ApiNomina.Repository.ticmov_invercolok.TblDctosRepoTicmov_invercolok;

@Service
public class TblDctosServiceTicmov_invercolok {
	
	@Autowired
	TblDctosRepoTicmov_invercolok tblDctosRepoTicmov_invercolok;
	
	public List<TblDctosDTO> listaDcto(int idLocal, int indicador, int idTipoOrden, int idDcto, Double xPorcentajeRteIva, Double xPorcentajeRteFuente ){
		
		List<TblDctosDTO> lista = tblDctosRepoTicmov_invercolok.listaDcto(idLocal, indicador, idTipoOrden, idDcto, xPorcentajeRteIva, xPorcentajeRteFuente);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaUnDcto(int idLocal, int IdTipoOrden, int Indicador, int idDcto ){
		
		List<TblDctosDTO> lista = tblDctosRepoTicmov_invercolok.listaUnDcto(idLocal, IdTipoOrden, Indicador, idDcto);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaUnDctoFCH(int idLocal, int IdTipoOrden, int idDcto, int Indicador){
				
		List<TblDctosDTO> lista = tblDctosRepoTicmov_invercolok.listaUnDctoFCH(idLocal, IdTipoOrden, idDcto, Indicador);
		
		return lista;
		
	}
	
	public Integer listaUnDctoIdOrden(int idLocal, int IdTipoOrden, int idDcto, int Indicador) {
		
		Integer idOrden = tblDctosRepoTicmov_invercolok.listaUnDctoIdOrden(idLocal, IdTipoOrden, idDcto, Indicador);
		
		return idOrden;
	}
	
	public List<TblDctosDTO1> listaUnDctoFCH1(int idLocal, int IdTipoOrden, int idorden){
		
		List<TblDctosDTO1> lista = tblDctosRepoTicmov_invercolok.listaUnDctoFCH1(idLocal, IdTipoOrden, idorden);
		
		return lista;
		
	}
	
	

	
	
	public List<TblDctosDTO> detallaUnPedidoCopia(int IdTipoOrden, int idorden, int idLocal){
		
		
		List<TblDctosDTO> lista = tblDctosRepoTicmov_invercolok.detallaUnPedidoCopia(IdTipoOrden, idorden, idLocal);
		
		return lista;
		
	}
	
	
	public List<TblDctosDTO> listaDctoNE(int idLocal, int IdTipoOrden, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoTicmov_invercolok.listaDctoNE(idLocal, IdTipoOrden, idDcto);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaDctoNomina(int idLocal, int IdTipoOrden, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoTicmov_invercolok.listaDctoNomina(idLocal, IdTipoOrden, idDcto);
		
		return lista;
	}

}
