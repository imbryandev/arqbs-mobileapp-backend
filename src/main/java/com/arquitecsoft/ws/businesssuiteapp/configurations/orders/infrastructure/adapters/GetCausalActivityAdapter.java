package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetCausalActivityOutport;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.json.Json;
import javax.json.JsonArrayBuilder;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;
import static com.arquitecsoft.ws.businesssuiteapp.util.Util.resultSetToJson;

@Component
public class GetCausalActivityAdapter implements GetCausalActivityOutport {
    static final String TAG = GetCausalActivityAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<CausalActivity> getCausalActivity(String activityId) throws Exception{

        EntityManager em = null;
        List<CausalActivity> list = new ArrayList<>();
        CausalActivity causalActivity;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getCausalActividad");
            query.registerStoredProcedureParameter("inuIdActividad", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuCausalActividad", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuIdActividad", activityId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuCausalActividad");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getCausalActivity: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    causalActivity = new CausalActivity();
                    causalActivity.setCausalActivityId(crs.getLong("idCausalActividad"));
                    causalActivity.setDescription(crs.getString("descripcion"));
                    causalActivity.setCausalType(crs.getString("tipocausal"));
                    causalActivity.setActivityId(crs.getLong("idactividad"));
                    causalActivity.setAdditionalData(crs.getString("datosadicionales"));

                    list.add(causalActivity);
                }
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getCausalActivity ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
