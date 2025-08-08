package com.ApiNomina.Model.wp_ami;

import java.io.Serializable;

public class tblAgendaLogVisitasWp_amiPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer idLocal;
	
	
	private Integer IDLOG;
	
	public tblAgendaLogVisitasWp_amiPK() {
		super();
	}
	public tblAgendaLogVisitasWp_amiPK(Integer idlocal,  Integer IDLOG) {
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
