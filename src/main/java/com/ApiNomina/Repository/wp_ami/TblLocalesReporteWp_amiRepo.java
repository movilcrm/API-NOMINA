package com.ApiNomina.Repository.wp_ami;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiNomina.Model.wp_ami.TblLocalesReporteWp_ami;
import com.ApiNomina.Projection.TblLocalesReporteDTO;

@Repository
public interface TblLocalesReporteWp_amiRepo extends JpaRepository<TblLocalesReporteWp_ami, Integer> {
	
	@Query(value =  "select * "
			+ " from wp_ami.dbo.tbllocalesreporte "
			+ "where idlocal= ?1 "
			+ " and idreporte= ?2 ",
            nativeQuery = true)
	  List<TblLocalesReporteDTO> findByIdLocalAndIdReporte(int idLocal,  int idReporte );

}
