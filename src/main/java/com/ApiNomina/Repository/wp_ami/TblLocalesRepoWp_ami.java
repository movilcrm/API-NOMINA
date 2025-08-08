package com.ApiNomina.Repository.wp_ami;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.ApiNomina.Model.wp_ami.TblLocalesWp_ami;
import com.ApiNomina.Projection.TblLocalesDTO;

@Repository
public interface TblLocalesRepoWp_ami extends JpaRepository<TblLocalesWp_ami, Integer> {
	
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
			+ "            FROM wp_ami.dbo.tblLocales                            "          
			+ "            INNER JOIN                                            "          
			+ "            wp_ami.dbo.tblLocalesCaja                             "          
			+ "            ON tblLocales.idLocal = tblLocalesCaja.idLocal        "          
			+ "            where tblLocales.idlocal = ?1                         "          
			+ "            and tblLocalesCaja.idCaja = ?2                        "
			+ "             and tblLocalesCaja.idTipoCaja = 1                    ",
			nativeQuery = true)
	List<TblLocalesDTO>  ObtenerLocal(int idLocal, int idCaja);
	
	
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
			+ "            FROM wp_ami.dbo.tblLocales          "          
			+ "            where idlocal = ?1                              " ,
			nativeQuery = true)
	List<TblLocalesDTO>  infoLocal(int idLocal);
	
	
	@Query(value = "SELECT tblLocales.email " + 
			  "FROM wp_ami.dbo.tblLocales " +
			  "WHERE tblLocales.idLocal = ?1 ",
			nativeQuery = true)
	    String ObtenerEmail(int idLocal);
	
	
	@Query(value = "SELECT tblLocales.razonSocial " + 
			"FROM wp_ami.dbo.tblLocales " +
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
              + " FROM wp_ami.dbo.tblLocales              "
              + " INNER JOIN wp_ami.dbo.tblCiudades       "
              + " ON tblLocales.idDptoCiudad = "
              + "         tblCiudades.idCiudad "
              + " WHERE idlocal=   ?1            ",
				nativeQuery = true)
		List<TblLocalesDTO>  listaLocalFCH(int idLocal);

}
