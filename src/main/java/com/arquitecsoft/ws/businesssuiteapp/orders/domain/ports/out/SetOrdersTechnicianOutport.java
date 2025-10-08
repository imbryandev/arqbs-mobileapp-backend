package com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.response.SetOrdersTechnicianResponse;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;

public interface SetOrdersTechnicianOutport {
    SetOrdersTechnicianResponse setOrdersTechnician(Order order, String sbDatoAdicActXMLIni, String sbDatoAdicActAnteXMLIni, String sbItemActXMLIni, String sbItemActAnteXMLIni) throws Exception;
}
