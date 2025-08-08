package com.ApiNomina.Repository.dbaquamovil;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiNomina.Model.dbaquamovil.TblLocalesDbaquamovil;
import com.ApiNomina.Projection.TblLocalesDTO;

@Repository
public interface TblLocalesRepoDbaquamovil extends JpaRepository<TblLocalesDbaquamovil, Integer> {
	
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
			+ "            FROM bdaquamovil.dbo.tblLocales                       "          
			+ "            INNER JOIN                                            "          
			+ "            bdaquamovil.dbo.tblLocalesCaja                        "          
			+ "            ON tblLocales.idLocal = tblLocalesCaja.idLocal        "          
			+ "            where tblLocales.idlocal = ?1                         "          
			+ "            and tblLocalesCaja.idCaja = ?2                        "
			+ "             and tblLocalesCaja.idTipoCaja = 1                    ",
			nativeQuery = true)
	List<TblLocalesDTO>  ObtenerLocal(int idLocal, int idCaja );
	
	
	@Query(value = "           SELECT tblLocales.idApiFinancia                   "                  
			+ "            FROM bdaquamovil.dbo.tblLocales                       "                           
			+ "            where tblLocales.idlocal = ?1                         ",
			nativeQuery = true)
	  Integer  ObtenerIdApiFinancia(int idLocal);
	
	
	   @Query(value = "SELECT tblLocales.email " + 
			  "FROM bdaquamovil.dbo.tblLocales " +
			  "WHERE tblLocales.idLocal = ?1 ",
			nativeQuery = true)
	    String ObtenerEmail(int idLocal);
	   
//------------------------------------------------------------------------------------------------------------------------------------------------
	   
	   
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
               + " FROM bdaquamovil.dbo.tblLocales              "
               + " INNER JOIN bdaquamovil.dbo.tblCiudades       "
               + " ON tblLocales.idDptoCiudad = "
               + "         tblCiudades.idCiudad "
               + " WHERE idlocal=   ?1            ",
				nativeQuery = true)
		List<TblLocalesDTO>  listaLocalFCH(int idLocal);

}
