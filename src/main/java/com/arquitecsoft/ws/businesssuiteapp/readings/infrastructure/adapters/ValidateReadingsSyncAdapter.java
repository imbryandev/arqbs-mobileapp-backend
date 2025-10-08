package com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters.GetItemsByActivityAdapter;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.ValidateReadingsSyncOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class ValidateReadingsSyncAdapter implements ValidateReadingsSyncOutport {
    static final String TAG = ValidateReadingsSyncAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;

    @Override
    public GenericResponse validateReadingsSync(Double periodId, Long technicianId) {
        EntityManager em = null;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_validaSincronizaLectura");
            query.registerStoredProcedureParameter("inuPeriConsu", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("nuUsuLog", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuPeriConsu", periodId);
            query.setParameter("nuUsuLog", technicianId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");
            log(TAG, "validateReadingsSync procedure response: " + v_code + ", " + v_errm);
            return new GenericResponse(v_code, v_errm);
        } catch (Exception ex) {
            log(TAG, "validateReadingsSync ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
