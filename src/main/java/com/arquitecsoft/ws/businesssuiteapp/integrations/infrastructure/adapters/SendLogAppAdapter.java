package com.arquitecsoft.ws.businesssuiteapp.integrations.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.integrations.SendComplaintEmail;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.SendLogApp;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SendLogAppResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.SendLogAppOutport;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;
import static com.arquitecsoft.ws.businesssuiteapp.util.Util.resultSetToJson;

@Component
public class SendLogAppAdapter implements SendLogAppOutport {
    static final String TAG = SendLogAppAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;

    @Override
    public SendLogAppResponse sendLogApp(String route) {
        String host = "smtp.gmail.com";
        String correoFrom = "adminrequest@arquitecsoft.com";
        String correoTo = "manuelm@arquitecsoft.com";
        String clave = "time2change2017";
        String puerto = "587";
        //PAth full separado por punto y coma
        String fullPathAdjunto = route + "/logerrores.log;";
        //Nombre separado por punto y coma
        String nombreAdjunto = "logerrores.log;";
        String cuerpo = "Log de errores de la app";
        String asunto = "Reporte  Errores App Suspensiones";

        //Valida que el archivo se alla creado
        int nuError = SendComplaintEmail.enviarCorreo(
                host, correoFrom, correoTo, clave, puerto,
                fullPathAdjunto, nombreAdjunto, cuerpo, asunto
        );
        SendLogAppResponse sendLogAppResponse = new SendLogAppResponse(nuError, "Correo enviado correctamente");
        return sendLogAppResponse;
    }



    @Override
    public HashMap<String, Parameter> getParamsSendFileByOrder() throws Exception {
        EntityManager em = null;
        HashMap<String, Parameter> parametersList = new HashMap<>();
        try{
            em = emf.createEntityManager();
            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.getParamSendFotoByOrder");

            // Register the parameters
            query.registerStoredProcedureParameter("ocuParametros", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            // Execute the query
            query.execute();

            // Retrieve the output parameters
            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuParametros");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getAdditionalItemsByActivity: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    parametersList.put(crs.getString("ID"), new Parameter(
                        crs.getString("ID"),
                        crs.getString("VALUE_"),
                        0.0,
                        crs.getString("DESCRIPTION")
                    ));
                }
            }

            return parametersList;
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
