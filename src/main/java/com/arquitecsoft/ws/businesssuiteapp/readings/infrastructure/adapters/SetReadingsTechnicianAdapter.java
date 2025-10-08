package com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters.GetItemsByActivityAdapter;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.response.SetReadingsResponse;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.SetReadingsTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.models.Location;
import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.sql.Date;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class SetReadingsTechnicianAdapter implements SetReadingsTechnicianOutport {
    static final String TAG = GetItemsByActivityAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public SetReadingsResponse setReadingsTechnician(Reading reading) throws Exception {
        EntityManager em = null;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_setLecturasTecnico");
            query.registerStoredProcedureParameter("inuLectura", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdObservacion", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("idtFechaLect", Date.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdNovedad", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("isbDescnovedad", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuOrdenLect", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdCausal", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdPeriodo", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdTecnico", Double.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdmelecpuntomedi", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("iclJsonDatos", String.class, ParameterMode.IN);

            query.setParameter("inuLectura", reading.getReading());
            query.setParameter("inuIdObservacion", reading.getObservationId());
            query.setParameter("idtFechaLect", new Date(simpleDateFormat.parse(reading.getDateTime()).getTime()));
            query.setParameter("inuIdNovedad", reading.getNoveltyId());
            query.setParameter("isbDescnovedad", reading.getNoveltyDescription());
            query.setParameter("inuOrdenLect", reading.getReadingOrder());
            query.setParameter("inuIdCausal", reading.getCausalId());
            query.setParameter("inuIdPeriodo", reading.getPeriodId());
            query.setParameter("inuIdTecnico", reading.getTechnicianId());
            query.setParameter("inuIdmelecpuntomedi", reading.getReadingId());

            //Location coords
            Location location = new Location();
            location.setCoordX(reading.getLongitude());
            location.setCoordY(reading.getLatitude());
            location.setCoordZ(reading.getAltitude());
            location.setCoordsSystem(reading.getCoordsSystem());

            String jsonLocation = new Gson().toJson(location);
            jsonLocation = jsonLocation.replace("\"", "&quot;");

            query.setParameter("iclJsonDatos", jsonLocation);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            return new SetReadingsResponse(v_code, v_errm, reading.getReadingId());
        } catch (Exception ex) {
            log(TAG, "getItemsByActivity ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
