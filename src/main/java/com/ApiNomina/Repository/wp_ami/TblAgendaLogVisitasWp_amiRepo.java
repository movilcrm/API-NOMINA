package com.ApiNomina.Repository.wp_ami;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiNomina.Model.wp_ami.tblAgendaLogVisitasWp_ami;
import com.ApiNomina.Projection.TblAgendaLogVisitasDTO;

@Repository
public interface TblAgendaLogVisitasWp_amiRepo extends JpaRepository<tblAgendaLogVisitasWp_ami, Integer> {
	
	@Query(value =  "select tblagendalogvisitas.idlog,          "
            + "        tblagendalogvisitas.idcliente,     "
            + "        tblagendalogvisitas.idusuario,     "
            + "        tblagendalogvisitas.idlocaltercero,"
            + "        tblagendalogvisitas.idperiodo,     "
            + "        tblagendalogvisitas.fechavisita,   "
            + "        tblagendalogvisitas.idestadovisita,"
            + "        tblagendalogvisitas.estado,        "
            + "        tblagendalogvisitas.idlocal,       "
            + "        tblagendalogvisitas.iptx,          "
            + "        tblagendalogvisitas.fechatx,       "
            + "      ltrim(substring(convert(varchar(20), "
            + "  tblagendalogvisitas.fechatx, 22), 10,5)+ "
            + "                right(convert(varchar(20), "
            + "    tblagendalogvisitas.fechatx, 22), 3))  "
            + "                                as horatx, "
            + "        tblagendalogvisitas.fechatxinicio  "                
            + "from       wp_ami.dbo.tblagendalogvisitas             "
            + "inner join wp_ami.dbo.tbldctosordenes                 "
            + "on tblagendalogvisitas.idlog       =       "
            + "                    tbldctosordenes.idlog  "
            + "and tblagendalogvisitas.idlocal       =    "
            + "                 tbldctosordenes.idlocal  "
            + "where  tbldctosordenes.idlocal     = ?1            "
            + "and    tbldctosordenes.idtipoorden =  ?2      "
            + "and    tbldctosordenes.idorden     =   ?3    " ,
			nativeQuery = true)
	List<TblAgendaLogVisitasDTO>  listaOrdenFCH(int idLocal, int idTipoOrden, int idOrden);

}
