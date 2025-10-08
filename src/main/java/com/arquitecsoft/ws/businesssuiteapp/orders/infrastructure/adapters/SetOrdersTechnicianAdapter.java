package com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.response.SetOrdersTechnicianResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.SetOrdersTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import com.arquitecsoft.ws.businesssuiteapp.util.models.Location;
import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class SetOrdersTechnicianAdapter implements SetOrdersTechnicianOutport {
    static final String TAG = SetOrdersTechnicianAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public SetOrdersTechnicianResponse setOrdersTechnician(Order order, String sbDatoAdicActXMLIni, String sbDatoAdicActAnteXMLIni, String sbItemActXMLIni, String sbItemActAnteXMLIni) throws Exception {

        EntityManager em = null;
        int contParam;
        int contValue = 19; // Número de parámetros de entrada: inu | isb | icu | in | id | ixml
        long idGrupoAct = 0;
        long idGrupoActAnte = 0;

        try{
            em = emf.createEntityManager();

            // Prepare the stored procedure call using native query
            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getOrdenesTecnico");

            query.registerStoredProcedureParameter("inuOtActivi", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuTrabReal", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuTramite", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuTramiteAnte", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuCausaTra", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuTecnico", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbObservac", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("idtfechEjec", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuGrupoAct", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuGrupoActAnte", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ixmlDatosAd", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ixmlDatosAdAnte", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbPrograma", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("iinuidusuaa", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ixmlDatosIt", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ixmlDatosItAnte", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ixmlDatosItAdi", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("idtfechfinEjec", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbtipocausal", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("iclJsonDatos", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            // Establecer valores de parámetros
            query.setParameter("inuOtActivi", order.getOrderId());
            query.setParameter("inuTrabReal", order.getActivityId());
            query.setParameter("inuTramite", order.getTransactId());
            query.setParameter("inuTramiteAnte", order.getLastTransactId());
            query.setParameter("inuCausaTra", order.getCausaId());
            query.setParameter("inuTecnico", order.getTechnicianId());
            query.setParameter("isbObservac", order.getObservation());
            query.setParameter("idtfechEjec", order.getExecDate());
            query.setParameter("inuGrupoAct", idGrupoAct);
            query.setParameter("inuGrupoActAnte", idGrupoActAnte);
            query.setParameter("ixmlDatosAd", sbDatoAdicActXMLIni);
            query.setParameter("ixmlDatosAdAnte", sbDatoAdicActAnteXMLIni);
            query.setParameter("isbPrograma", "APP");
            query.setParameter("iinuidusuaa", order.getAssignedUserId());
            query.setParameter("ixmlDatosIt", sbItemActXMLIni);
            query.setParameter("ixmlDatosItAnte", sbItemActAnteXMLIni);
            query.setParameter("ixmlDatosItAdi", sbItemActAnteXMLIni);
            query.setParameter("idtfechfinEjec", order.getEndExecDate());
            query.setParameter("isbtipocausal", order.getCausalType());

            Location location = new Location();
            location.setCoordX(order.getLongitude());
            location.setCoordY(order.getLatitude());
            location.setCoordZ(order.getAltitude());
            location.setCoordsSystem(order.getCoordsSystem());

            String jsonLocation = new Gson().toJson(location);
            jsonLocation = jsonLocation.replace("\"", "&quot;");

            query.setParameter("iclJsonDatos", jsonLocation);

            log(TAG, "setOrdersTechnician JSON Location: " + jsonLocation);

            // Ejecutar la consulta
            query.execute();

            // Obtener los parámetros de salida
            int errorId = (Integer) query.getOutputParameterValue("v_code");
            String errorMessage = (String) query.getOutputParameterValue("v_errm");

            return new SetOrdersTechnicianResponse(errorId, errorMessage, order.getOrderId());

        }catch (Exception e){
            log(TAG, "setOrdersTechnician ERROR", e);
            throw e;
        }
    }
}
