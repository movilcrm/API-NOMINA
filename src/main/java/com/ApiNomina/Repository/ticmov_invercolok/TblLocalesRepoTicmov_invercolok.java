package com.ApiNomina.Repository.ticmov_invercolok;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.ApiNomina.Model.ticmov_invercolok.TblLocalesTicmov_invercolok;
import com.ApiNomina.Projection.TblLocalesDTO;

@Repository
public interface TblLocalesRepoTicmov_invercolok extends JpaRepository<TblLocalesTicmov_invercolok, Integer> {
	
	@Query(value = "           SELECT tblLocales.idLocal,                             "          
			+ "                 tblLocales.nombreLocal,                          "          
			+ "          	   tblLocales.direccion,                             "          
			+ "          	   tblLocales.telefono,                              "          
			+ "          	   tblLocales.email,                                 "          
			+ "          	   tblLocales.token,                                 "   
			+ "          	   tblLocales.pathReport,                            "
			+ "          	   tblLocales.pathImagen,                            "
			+ "          	   tblLocalesCaja.idCaja,                            "          
			+ "          	   tblLocalesCaja.prefijo,                           "          
			+ "          	   tblLocalesCaja.resolucion                         "          
			+ "            FROM ticmov_invercolok.dbo.tblLocales                 "          
			+ "            INNER JOIN                                            "          
			+ "            ticmov_invercolok.dbo.tblLocalesCaja                  "          
			+ "            ON tblLocales.idLocal = tblLocalesCaja.idLocal        "          
			+ "            where tblLocales.idlocal = ?1                         "          
			+ "            and tblLocalesCaja.idCaja = ?2                        " 
			+ "             and tblLocalesCaja.idTipoCaja = 1                    ",
			nativeQuery = true)
	List<TblLocalesDTO>  ObtenerLocal(int idLocal, int idCaja );
	
	
	@Query(value =  "          SELECT idLocal                                   "          
			+ "                ,nombreLocal                               "          
			+ "                ,razonSocial                               "          
			+ "                ,nit                                       "          
			+ "                ,direccion                                 "          
			+ "                ,telefono                                  "          
			+ "                ,fax                                       "          
			+ "                ,regimen                                   "          
			+ "                ,resolucion                                "          
			+ "                ,fechaResolucion                           "          
			+ "                ,ciudad                                    "          
			+ "                ,txtFactura                                "
			+ "                ,txtLegal                                  "
			+ "                ,textoEmail                                "
			+ "                ,idRteCree                                 "
			+ "                ,prefijo                                   "          
			+ "                ,email                                     "          
			+ "                ,pathReport                                "          
			+ "                ,pathImagen                                "          
			+ "                ,token                                     "          
			+ "                ,idResolucion                              "          
			+ "                ,idResolucionNC                            "          
			+ "                ,idResolucionND                            "          
			+ "                ,idDptoCiudad                              "  
			+ "                ,nitNE                                     "
			+ "                ,pathFileGral                              "          
			+ "            FROM ticmov_invercolok.dbo.tblLocales          "          
			+ "            where idlocal = ?1                              " ,
			nativeQuery = true)
     	List<TblLocalesDTO>  infoLocal(int idLocal);
	
	
	@Query(value =  " select tbllocalescaja.idlocal,"
            + "        tbllocalescaja.idcaja,     "
            + "        tbllocalescaja.idtipocaja, "
            + "        tbllocalescaja.textorango, "
            + "        tbllocalescaja.rango,      "
            + "        tbllocalescaja.prefijo,    "
            + "        tbllocalescaja.estado,     "
            + "        tbllocalescaja.idseq,      "
            + "        tbllocalescaja.iplocal,    "
            + "        tbllocalescaja.resolucion, "
            + "        tbllocalescaja.indicador   "
            + " from   ticmov_invercolok.dbo.tbldctos                   "
            + " inner join ticmov_invercolok.dbo.tbldctosordenes        "
            + " on tbldctos.idlocal      =        "
            + "           tbldctosordenes.idlocal "
            + " and tbldctos.idtipoorden =        "
            + "       tbldctosordenes.idtipoorden "
            + " and tbldctos.idorden     =        "
            + "           tbldctosordenes.idorden "
            + " inner join ticmov_invercolok.dbo.tblagendalogvisitas    "
            + " on tbldctosordenes.idlog =        "
            + "         tblagendalogvisitas.idlog "
            + " and tbldctosordenes.idlocal =     "
            + "       tblagendalogvisitas.idlocal "
            + " inner join ticmov_invercolok.dbo.tbllocalescaja         "
            + " on tbldctos.indicador      =      "
            + "          tbllocalescaja.indicador "
            + " and tbldctos.idlocal      =       "
            + "          tbllocalescaja.idlocal   "
            + " where tbldctos.idlocal      =  ?1   "
            + " and   tbldctos.idtipoorden  =  ?2   "
            + " and   tbldctos.idorden      =  ?3   " ,
			nativeQuery = true)
	    List<TblLocalesDTO>  listaResolucionFCH(int idLocal, int idTipoOrden, int idOrden);
	
	
	
	   @Query(value = "SELECT tblLocales.email " + 
				  "FROM ticmov_invercolok.dbo.tblLocales " +
				  "WHERE tblLocales.idLocal = ?1 ",
				nativeQuery = true)
		    String ObtenerEmail(int idLocal);
	   
		@Query(value = "SELECT tblLocales.razonSocial " + 
				"FROM ticmov_invercolok.dbo.tblLocales " +
				"WHERE tblLocales.idLocal = ?1 ",
				nativeQuery = true)
		String ObtenerRazonSocial(int idLocal);
		
		//-----------------------------------------------------------------------------------------------
		
		
		 @Query(value = " SELECT  idLocal              "
	               + " ,razonSocial                 "
	               + " ,direccion                   "
	               + " ,telefono                    "
	               + " ,email                       "
	               + " ,token                       "
	               + " ,idSoftwareNEDian            "
	               + " ,nitNE                       "
	               + " ,tblCiudades.id              "
	               + " ,testID                      "   
	               + " ,pinSw                       "                      
	               + " FROM ticmov_invercolok.dbo.tblLocales              "
	               + " INNER JOIN ticmov_invercolok.dbo.tblCiudades       "
	               + " ON tblLocales.idDptoCiudad = "
	               + "         tblCiudades.idCiudad "
	               + " WHERE idlocal=   ?1            ",
					nativeQuery = true)
			List<TblLocalesDTO>  listaLocalFCH(int idLocal);

}
