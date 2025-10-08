package com.arquitecsoft.ws.businesssuiteapp.technicians.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters.GetCausalActivityAdapter;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.response.ValidateTechnicianAccessResponse;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.out.ValidateTechnicianAccessOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.Util;
import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class ValidateTechnicianAccessAdapter implements ValidateTechnicianAccessOutport {
    static final String TAG = ValidateTechnicianAccessAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;

    @Override
    public Technician validateTechnicianAccessDB(String user, String password) throws Exception {
        log(TAG, "Entra validateTechnicianAccessDB");
        EntityManager em = null;
        Technician technician;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_validaAccesoTecnico");
            query.registerStoredProcedureParameter("isbUser", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbPassword", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("onuIdTecnico", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("onuIdUsuario", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbNombreTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbCedulaTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbTelefonoTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbCorreoTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("isbUser", user);
            query.setParameter("isbPassword", password);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            technician = new Technician();
            technician.setTechnicianId((int) query.getOutputParameterValue("onuIdTecnico"));
            technician.setUserId((int) query.getOutputParameterValue("onuIdUsuario"));
            technician.setTechnicianName((String) query.getOutputParameterValue("osbNombreTecnico"));
            technician.setTechnicianIdent((String) query.getOutputParameterValue("osbCedulaTecnico"));
            technician.setTechnicianPhone((String) query.getOutputParameterValue("osbTelefonoTecnico"));
            technician.setTechnicianEmail((String) query.getOutputParameterValue("osbCorreoTecnico"));

            return technician;
        } catch (Exception ex) {
            log(TAG, "validateTechnicianAccessDB ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    @Override
    public ValidateTechnicianAccessResponse validateTechnicianAccessDBV5(String user, String password) throws Exception {
        log(TAG, "Entra validateTechnicianAccessDBV5");
        try {
            //Util.log(TAG, methodName + " User, " + user);
            //Util.log(TAG, methodName + " Password, " + password);
            //Util.log(TAG, methodName + " xsrfToken, " + xsrfToken);

//            String URL = "https://" + Util.COMPANY.toLowerCase() + "-" + Util.ENVIRONTMENT_NAME.toLowerCase() +".saas.arqbs.com/api/arqbs-security/login"; //PRD O SQA
//            String URL = "https://" + Util.COMPANY.toLowerCase() + "-" + "soporte" +".saas.arqbs.com/api/arqbs-security/login"; //SPT
              String URL = "https://" + Util.COMPANY.toLowerCase() + "-" + "dev" +".saas.arqbs.com/api/arqbs-security/login"; //DEV
//            String URL = "https://" + Util.COMPANY.toLowerCase() + "-" + "mig" +".saas.arqbs.com/api/arqbs-security/login"; //MIG

            Unirest.config().verifySsl(false);
            HttpResponse<String> response = Unirest.post(URL)
                    //.header("X-XSRF-TOKEN", xsrfToken)
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    //.header("Cookie", "XSRF-TOKEN="+xsrfToken)
                    .field("user", user)
                    .field("password", password)
                    .asString();
            log(TAG, "response Unirest: " + response.getBody());
            if(response == null || !response.isSuccess()){
                throw new Exception("Unirest request failed");
            }

            log(TAG, "validateTechnicianAccessDBV5 Response: " + response.getBody());
            return new Gson().fromJson(response.getBody(), ValidateTechnicianAccessResponse.class);

        } catch (Exception ex) {
            log(TAG, "validateTechnicianAccessDBV5 ERROR", ex);

            throw ex;
        }
    }
}
