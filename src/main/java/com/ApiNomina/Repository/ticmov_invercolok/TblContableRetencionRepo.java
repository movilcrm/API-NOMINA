package com.ApiNomina.Repository.ticmov_invercolok;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiNomina.Model.ticmov_invercolok.TblLocalesTicmov_invercolok;
import com.ApiNomina.Model.ticmov_invercolok.tblContableRetencion;

@Repository
public interface TblContableRetencionRepo extends JpaRepository<tblContableRetencion, Integer> {
	
	@Query(value = "select  tblcontableretencion.porcentajeretencion "
            + "from ticmov_invercolok.dbo.tblContableRetencion                        "
            + "where tblcontableretencion.idconcepto        = ?1        "
            + "and   tblcontableretencion.idtipoordenalcance=  ?1  ",
			nativeQuery = true)
	  Double traePorcentaje (int idConcepto);

}
