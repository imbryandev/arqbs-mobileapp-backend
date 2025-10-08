package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetOrderActivitiesOutport;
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
public class GetOrderActivitiesAdapter implements GetOrderActivitiesOutport {
    static final String TAG = GetOrderActivitiesAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<ActivityOrder> getOrderActivities() throws Exception {
        EntityManager em = null;
        List<ActivityOrder> list = new ArrayList<>();
        ActivityOrder activityOrder;

        try {
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getActividadesIntegraMovil");
            query.registerStoredProcedureParameter("ocuDatActInteMov", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuDatActInteMov");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getAdditionalDataByActivity: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    activityOrder = new ActivityOrder();
                    activityOrder.setActivityId(crs.getLong("idactividad"));
                    activityOrder.setActivityDesc(crs.getString("descactividad"));
                    activityOrder.setDependencyId(crs.getLong("iddependencia"));
                    activityOrder.setTimeResponsible(crs.getString("respotiempo"));
                    activityOrder.setMobileIntegrate(crs.getString("integra_movil"));
                    activityOrder.setActivityGroupId(crs.getLong("idgrupoactividad"));
                    activityOrder.setClientContactable(crs.getString("contacta_cliente"));

                    list.add(activityOrder);
                }
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getAdditionalDataByActivity ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
