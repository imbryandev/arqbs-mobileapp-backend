package com.arquitecsoft.ws.businesssuiteapp.parameters.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.ports.out.GetParameterOutport;
import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class GetParameterAdapter implements GetParameterOutport {
    static final String TAG = GetParameterAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;

    @Override
    public Parameter getParameter(String parameterId) throws Exception {
        EntityManager em = null;
        Parameter parameter = new Parameter();

        try {
            em = emf.createEntityManager();

            Query q = em.createNativeQuery(
                    "SELECT * FROM GEPARAMETRO WHERE IDPARAMETRO = ?",
                    Object.class
            );

            q.setParameter(1, parameterId);

            Object[] result = (Object[]) q.getResultList().getFirst();
            log(TAG, "result: " + new Gson().toJson(result));

            parameter.setId(String.valueOf(result[0]));
            parameter.setParavanu(result[1] == null ? 0.0 : Double.parseDouble(result[1].toString()));
            parameter.setParavava(String.valueOf(result[2]));
            parameter.setDescription(String.valueOf(result[3]));

            return parameter;
        } catch (Exception ex) {
            log(TAG, "getParameter ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
