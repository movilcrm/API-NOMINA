package com.ApiNomina.Repository.ticmov_invercolok;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiNomina.Model.ticmov_invercolok.TblAgendaLogVisitasTicmov_invercolok;
import com.ApiNomina.Projection.TblAgendaLogVisitasDTO;


@Repository
public interface TblAgendaLogVisitasTicmov_invercolokRepo extends JpaRepository<TblAgendaLogVisitasTicmov_invercolok, Integer> {
	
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
            + "from       ticmov_invercolok.dbo.tblagendalogvisitas             "
            + "inner join ticmov_invercolok.dbo.tbldctosordenes                 "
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
