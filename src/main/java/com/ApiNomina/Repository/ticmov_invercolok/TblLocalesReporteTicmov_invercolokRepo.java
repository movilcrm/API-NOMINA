package com.ApiNomina.Repository.ticmov_invercolok;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiNomina.Model.ticmov_invercolok.TblLocalesReporteTicmov_invercolok;
import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Projection.TblLocalesReporteDTO;

@Repository
public interface TblLocalesReporteTicmov_invercolokRepo extends JpaRepository<TblLocalesReporteTicmov_invercolok, Integer> {
	
	
	@Query(value =  "select * "
			+ " from ticmov_invercolok.dbo.tbllocalesreporte "
			+ "where idlocal= ?1 "
			+ " and idreporte= ?2 ",
            nativeQuery = true)
	  List<TblLocalesReporteDTO> findByIdLocalAndIdReporte(int idLocal,  int idReporte );

}
