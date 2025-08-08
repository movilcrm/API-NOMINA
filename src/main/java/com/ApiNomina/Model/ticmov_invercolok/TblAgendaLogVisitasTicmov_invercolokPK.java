package com.ApiNomina.Model.ticmov_invercolok;

import java.io.Serializable;

public class TblAgendaLogVisitasTicmov_invercolokPK  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer idLocal;
	
	
	private Integer IDLOG;
	
	public TblAgendaLogVisitasTicmov_invercolokPK() {
		super();
	}
	public TblAgendaLogVisitasTicmov_invercolokPK(Integer idlocal,  Integer IDLOG) {
		super();
		this.idLocal = idlocal;
		this.IDLOG = IDLOG;

	}
	public Integer getIdLocal() {
		return idLocal;
	}

	public Integer getIDLOG() {
		return IDLOG;
	}
	public void setIdLocal(Integer idLocal) {
		this.idLocal = idLocal;
	}

	public void setIDLOG(Integer IDLOG) {
		this.IDLOG = IDLOG;
	}

}
