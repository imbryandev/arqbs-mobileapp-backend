package com.arquitecsoft.ws.businesssuiteapp.technicians.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters.GetCausalActivityAdapter;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.out.ValidateTechnicianInfoOutport;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class ValidateTechnicianInfoAdapter implements ValidateTechnicianInfoOutport {
    static final String TAG = ValidateTechnicianInfoAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public Technician validateTechnicianInfo(String user) throws Exception {
        EntityManager em = null;
        Technician technician;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_validaInfoTecnico");
            query.registerStoredProcedureParameter("isbUser", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("onuIdTecnico", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("onuIdUsuario", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbNombreTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbCedulaTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbTelefonoTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("osbCorreoTecnico", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("isbUser", user);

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
            log(TAG, "ValidateTechnicianInfoAdapter ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
