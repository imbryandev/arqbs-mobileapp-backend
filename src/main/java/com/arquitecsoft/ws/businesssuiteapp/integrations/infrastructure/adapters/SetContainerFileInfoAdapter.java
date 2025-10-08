package com.arquitecsoft.ws.businesssuiteapp.integrations.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.SetContainerFileInfoOutport;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class SetContainerFileInfoAdapter implements SetContainerFileInfoOutport {
    static final String TAG = SetContainerFileInfoAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public SetFileUrlResponse setContainerFileInfo(Long identity, int identityType, String fileName, String url, String checkSum, int bucketId) throws Exception {
        EntityManager em = null;
        SetFileUrlResponse response;
        try{
            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_Insfidetailbuckets");

            // Register the parameters
            query.registerStoredProcedureParameter("inuIdentity", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdentitytype", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbNombreFile", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbUrl", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbChecksum", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdBuckets", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            // Set input parameters
            query.setParameter("inuIdentity", identity);
            query.setParameter("inuIdentitytype", identityType);
            query.setParameter("isbNombreFile", fileName);
            query.setParameter("isbUrl", url);
            query.setParameter("isbChecksum", checkSum);
            query.setParameter("inuIdBuckets", bucketId);

            // Execute the query
            query.execute();

            // Retrieve the output parameters
            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            response = new SetFileUrlResponse(v_code, v_errm, identity, identityType);

            return response;
        } catch (Exception ex) {
            log(TAG, "setContainerFileInfo ERROR", ex);
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
}
