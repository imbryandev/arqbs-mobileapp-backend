package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Critic;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out.GetCriticsOutport;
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
public class GetCriticsAdapter implements GetCriticsOutport {
    static final String TAG = GetCriticsAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;

    @Override
    public List<Critic> getCritics() throws Exception {
        EntityManager em = null;
        List<Critic> list = new ArrayList<>();
        Critic critic;

        try {
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getCriticas");
            query.registerStoredProcedureParameter("ocuValCritica", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuValCritica");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getCritics: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    critic = new Critic();
                    critic.setCriticId(crs.getInt("idCritica"));
                    critic.setServiceId(crs.getInt("idServicio"));
                    critic.setConceptId(crs.getInt("idConcepto"));
                    critic.setUsageId(crs.getInt("idUso"));
                    critic.setStratumId(crs.getInt("idEstrato"));
                    critic.setDownDeviation(crs.getInt("desviacionAbajo"));
                    critic.setUpDeviation(crs.getInt("desviacionArriba"));
                    critic.setInitialRange(crs.getLong("rangoIni"));
                    critic.setFinalRange(crs.getLong("rangoFin"));

                    list.add(critic);
                }
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getCritics ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
