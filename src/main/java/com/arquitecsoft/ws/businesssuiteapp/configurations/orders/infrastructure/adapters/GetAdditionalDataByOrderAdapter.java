package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetAdditionalDataByOrderOutport;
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
public class GetAdditionalDataByOrderAdapter implements GetAdditionalDataByOrderOutport {
    static final String TAG = GetAdditionalDataByActivityAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;

    @Override
    public List<AdditionalDataOrder> getAdditionalDataByOrder() throws Exception {

        EntityManager em = null;
        List<AdditionalDataOrder> list = new ArrayList<>();
        AdditionalDataOrder additionalDataOrder;

        try {
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getDatoAdicionalOrden");
            query.registerStoredProcedureParameter("ocuDatAdiOrden", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuDatAdiOrden");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getAdditionalDataByActivity: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    additionalDataOrder = new AdditionalDataOrder();
                    additionalDataOrder.setAdditionalDataOrderId(crs.getInt("idDatoAdicionalOrden"));
                    additionalDataOrder.setGroup(crs.getInt("grupo"));
                    additionalDataOrder.setDescription(crs.getString("descripcion"));
                    additionalDataOrder.setLegaType(crs.getString("tipoLega"));
                    additionalDataOrder.setCausalActivityId(crs.getInt("idCausActividad"));
                    additionalDataOrder.setActivityDescription(crs.getString("descripcionActividad"));
                    additionalDataOrder.setFlgActive(crs.getString("flgActivo"));
                    additionalDataOrder.setAdditionalDataDescription(crs.getString("descripcionDatoAdicional"));
                    additionalDataOrder.setMandatory(crs.getString("obligatorio"));
                    additionalDataOrder.setOrder(crs.getInt("orden"));
                    additionalDataOrder.setDataType(crs.getString("tipoDato"));
                    additionalDataOrder.setLov(crs.getString("lov"));

                    list.add(additionalDataOrder);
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
