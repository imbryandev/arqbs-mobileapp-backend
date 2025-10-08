package com.arquitecsoft.ws.businesssuiteapp.integrations.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.Bucket;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.GetBucketOutport;
import com.arquitecsoft.ws.businesssuiteapp.technicians.infrastructure.adapters.ValidateTechnicianAccessAdapter;
import com.arquitecsoft.ws.businesssuiteapp.util.Util;
import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class GetBucketAdapter implements GetBucketOutport {
    static final String TAG = GetBucketAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public Bucket getBucket() throws Exception {
        EntityManager em = null;
        Bucket bucket = new Bucket();
        String environmentName;

        try{

            environmentName = Util.getEnvironmentName();
            if("".equals(environmentName)){
                throw new Exception("No se pudo obtener el environmentName.");
            }

            em = emf.createEntityManager();

            Query q = em.createNativeQuery(
                    "SELECT * FROM FIBUCKETS WHERE TIPO = PKG_MDGEPARAMETRO.fNUGetPARAVANU('WSAPP_BUCKET_TIPO') AND AMBIENTE = ?",
                    Object.class
            );

            q.setParameter(1, environmentName);

            Object[] result = (Object[]) q.getResultList().getFirst();
            log(TAG, "result: " + new Gson().toJson(result));

            bucket.setBucketId((Integer) result[0]);
            bucket.setDescription((String) result[1]);
            bucket.setCompartment((String) result[2]);
            bucket.setCreationDate(String.valueOf(result[3]));
            bucket.setBucketName((String) result[4]);
            bucket.setRegion((String) result[5]);
            bucket.setExpirationHours((String) result[6]);
            bucket.setBucketNamespace((String) result[7]);
            bucket.setServiceBucketUrl((String) result[8]);
            bucket.setType((String) result[9]);
            bucket.setEnvironment((String) result[10]);

            log(TAG, "buckets/integrations count: " + result.length);
            return bucket;
        }catch (Exception ex) {
            log(TAG, "getBucket ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
