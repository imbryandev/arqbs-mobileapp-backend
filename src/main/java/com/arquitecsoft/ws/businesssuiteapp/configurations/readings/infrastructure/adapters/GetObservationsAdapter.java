package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Critic;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Observation;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out.GetObservationsOutport;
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
public class GetObservationsAdapter implements GetObservationsOutport {
    static final String TAG = GetObservationsAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<Observation> getObservations() throws Exception {
        EntityManager em = null;
        List<Observation> list = new ArrayList<>();
        Observation observation;

        try {
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getObservaciones");
            query.registerStoredProcedureParameter("ocuObservaciones", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuObservaciones");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getObservations: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    observation = new Observation();
                    observation.setObservationId(crs.getLong("idObservacion"));
                    observation.setName(crs.getString("nombre"));
                    observation.setCausalNuReading(crs.getString("causalNoLect"));
                    observation.setPhotoRequired(crs.getString("requierefoto"));
                    observation.setReadingRequired(crs.getString("lecturaRequerida"));
                    observation.setOrder(crs.getInt("orden"));

                    list.add(observation);
                }
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getObservations ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
