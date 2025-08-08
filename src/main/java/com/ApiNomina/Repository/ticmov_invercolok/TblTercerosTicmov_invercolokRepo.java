package com.ApiNomina.Repository.ticmov_invercolok;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiNomina.Model.ticmov_invercolok.TblTercerosTicmov_invercolok;
import com.ApiNomina.Projection.TblDctosDTO;
import com.ApiNomina.Projection.TblTercerosDTO;

@Repository
public interface TblTercerosTicmov_invercolokRepo extends JpaRepository<TblTercerosTicmov_invercolok, Integer> {

	
	 @Query(value = "select tblterceros.idlocal,            "
			    + "       tblterceros.idcliente,            "
			    + "       tblterceros.idtercero,            "
			    + "       tblterceros.tipoidtercero,        "
			    + "       tblterceros.digitoverificacion,   "
			    + "       tblterceros.idtipotercero,        "
			    + "       tblterceros.idpersona,            "
			    + "       tblterceros.idautoretenedor,      "
			    + "       tblterceros.idregimen,            "
			    + "       tblterceros.nombretercero,        "
			    + "       tblterceros.direcciontercero,     "
			    + "       tblterceros.iddptociudad,         "
			    + "       tblterceros.telefonofijo,         "
			    + "       tblterceros.telefonocelular,      "
			    + "       tblterceros.telefonofax,          "
			    + "       tblterceros.email,                "
			    + "       tblterceros.idformapago,          "
			    + "       tblterceros.estado,               "
			    + "       tblterceros.idruta,               "
			    + "       tblterceros.nombreempresa,        "
			    + "       tblterceros.cupocredito,          "
			    + "       tblterceros.indicador,            "
			    + " (select tblciudades.nombreciudad + '/' +"
			    + "         tblciudades.nombredpto          "
			    + "  from ticmov_invercolok.dbo.tblciudades                       "
			    + "  where tblciudades.idciudad      =      "
			    + "            tblterceros.iddptociudad)    "
			    + "                      as ciudadtercero,  "
			    + "       tblterceros.contactotercero,      "
			    + "       tblterceros.idlistaprecio,        "
			    + "       tblterceros.idvendedor,           "
			    + "       00 as idlocaltercero,             "
			    + "       tblterceros.cc_nit,               "
			    + "       tblterceros.observacion           "
			    + "from   ticmov_invercolok.dbo.tblterceros                       "
			    + "where  tblterceros.idtipotercero =  ?1 "
			    + "and tblterceros.idlocal       = ?2    "
			    + "and    tblterceros.idcliente   =  ?3    ",
             nativeQuery = true)
	  List<TblTercerosDTO> listaTerceroFCH(int idtipotercero, int idlocal, String idcliente);
}
