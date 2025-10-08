package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetAdditionalDataByActivityOutport;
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
public class GetAdditionalDataByActivityAdapter implements GetAdditionalDataByActivityOutport {
    static final String TAG = GetAdditionalDataByActivityAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<AdditionalDataActivity> getAdditionalDataByActivity(String activityId) throws Exception {
        EntityManager em = null;
        List<AdditionalDataActivity> list = new ArrayList<>();
        AdditionalDataActivity additionalDataActivity;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getDatoAdicionalActividad");
            query.registerStoredProcedureParameter("inuIdActividad", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuDatAdiActividad", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuIdActividad", activityId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuDatAdiActividad");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getAdditionalDataByActivity: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    additionalDataActivity = new AdditionalDataActivity();
                    additionalDataActivity.setAdditionalActivityDataId(rs.getLong("idDatoAdicionalActividad"));
                    additionalDataActivity.setDescription(rs.getString("descripcion"));
                    additionalDataActivity.setDataGroupId(rs.getLong("idGrupoDato"));
                    additionalDataActivity.setDataType(rs.getString("tipoDato"));
                    additionalDataActivity.setActivityId(rs.getString("idActividad"));
                    additionalDataActivity.setOtGroupId(rs.getLong("idGrupo"));
                    additionalDataActivity.setLov(rs.getString("lov"));
                    additionalDataActivity.setFlgCausalActivity(rs.getString("flgCausActividad"));
                    additionalDataActivity.setLength(rs.getDouble("longuitud"));
                    additionalDataActivity.setDetail(rs.getString("detail"));
                    additionalDataActivity.setMandatory(rs.getString("mandatory"));
                    additionalDataActivity.setMultiRegistry(rs.getString("multiregistro"));
                    additionalDataActivity.setGroupId(rs.getLong("idGrupo"));

                    list.add(additionalDataActivity);
                }
            }

            return list;
        }catch (Exception ex) {
            log(TAG, "getAdditionalDataByActivity ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
