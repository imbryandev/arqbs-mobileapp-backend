package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetItemsByActivityOutport;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;
import static com.arquitecsoft.ws.businesssuiteapp.util.Util.resultSetToJson;

@Component
public class GetItemsByActivityAdapter implements GetItemsByActivityOutport {
    static final String TAG = GetItemsByActivityAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<ActivityItem> getItemsByActivity(String activityId) throws Exception {
        EntityManager em = null;
        List<ActivityItem> list = new ArrayList<>();
        ActivityItem activityItem;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getItemsByActividad");
            query.registerStoredProcedureParameter("inuIdActividad", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuItmesActividad", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuIdActividad", activityId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuItmesActividad");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getItemsByActivity: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    activityItem = new ActivityItem();
                    activityItem.setActivityItemId(crs.getLong("idItemActividad"));
                    activityItem.setDescription(crs.getString("descripcion"));
                    activityItem.setActivityId(crs.getString("idActividad"));
                    activityItem.setQuantity(crs.getLong("cantidad"));
                    activityItem.setCostValue(crs.getLong("valorCosto"));
                    activityItem.setSaleValue(crs.getLong("valorVenta"));
                    activityItem.setItemId(crs.getLong("idItem"));

                    list.add(activityItem);
                }
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getItemsByActivity ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
