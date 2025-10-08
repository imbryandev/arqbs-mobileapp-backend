package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.TransactChange;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetTransactChangeOutport;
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
public class GetTransactChangeAdapter implements GetTransactChangeOutport {
    static final String TAG = GetTransactChangeAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<TransactChange> getTransactChange(String transactId) throws Exception {
        EntityManager em = null;
        List<TransactChange> list = new ArrayList<>();
        TransactChange transactChange;

        try {
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getCambioTramite");
            query.registerStoredProcedureParameter("inuIdTramte", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuCambioTramite", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuIdTramte", transactId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuCambioTramite");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getTransactChange: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    transactChange = new TransactChange();
                    transactChange.setTransactParentId(crs.getString("idTramitePadre"));
                    transactChange.setTransactId(crs.getString("idTramite"));
                    transactChange.setDescription(crs.getString("descripcion"));
                    transactChange.setActivityId(crs.getString("idActividad"));

                    list.add(transactChange);
                }
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getTransactChange ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
