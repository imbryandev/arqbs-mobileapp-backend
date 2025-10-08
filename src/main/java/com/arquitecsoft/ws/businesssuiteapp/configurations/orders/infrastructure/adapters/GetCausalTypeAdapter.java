package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalType;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetCausalTypeOutport;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

import javax.json.*;

@Component
public class GetCausalTypeAdapter implements GetCausalTypeOutport {
    static final String TAG = GetCausalTypeAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<CausalType> getCausalTypes() throws Exception {
        EntityManager em = null;
        List<CausalType> list = new ArrayList<>();

        try {
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getTipoCausal");
            query.registerStoredProcedureParameter("ocuTipoCausal", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            Object result = query.getOutputParameterValue("ocuTipoCausal");
            if (result instanceof ResultSet) {
                ResultSet rs = (ResultSet) result;

                // Crear un JsonArray para el logging
                JsonArrayBuilder jsonArrayBuilder = Json.createArrayBuilder();

                while (rs.next()) {
                    CausalType causalType = new CausalType();
                    causalType.setCausalTypeId(rs.getString("idTipoCausal"));
                    causalType.setDescription(rs.getString("descripcion"));
                    list.add(causalType);

                    // Agregar al JsonArray para logging
                    JsonObjectBuilder jsonObjectBuilder = Json.createObjectBuilder();
                    jsonObjectBuilder.add("IDTIPOCAUSAL", rs.getString("idTipoCausal"));
                    jsonObjectBuilder.add("DESCRIPCION", rs.getString("descripcion"));
                    jsonArrayBuilder.add(jsonObjectBuilder);
                }

                // Log the result
                log(TAG, "Result getCausalType: " + jsonArrayBuilder.build().toString());
            } else {
                log(TAG, "No ResultSet returned from stored procedure");
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getCausalTypes ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
