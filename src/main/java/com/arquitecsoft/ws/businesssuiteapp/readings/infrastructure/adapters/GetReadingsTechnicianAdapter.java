package com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.GetReadingsTechnicianOutport;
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
public class GetReadingsTechnicianAdapter implements GetReadingsTechnicianOutport {
    static final String TAG = GetReadingsTechnicianAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<Reading> getReadingsTechnician(String technicianId) throws Exception {
        EntityManager em = null;
        List<Reading> list = new ArrayList<>();
        Reading reading;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getLecturasTecnico");
            query.registerStoredProcedureParameter("inuIdTecnico", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuLecturasTecnico", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuIdTecnico", technicianId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuLecturasTecnico");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getReadingsTechnician: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    reading = new Reading();
                    reading.setReadingId(crs.getLong("idLectura"));
                    reading.setMeterId(crs.getString("medidor"));
                    reading.setTechnicianId(Long.valueOf(technicianId));
                    reading.setRouteId(crs.getString("idRuta"));
                    reading.setPeriodId(crs.getDouble("idPeriodo"));
                    reading.setContract(crs.getString("contrato"));
                    reading.setProduct(crs.getString("producto"));
                    reading.setNeighborhood(crs.getString("barrio"));
                    reading.setAddress(crs.getString("direccion"));
                    reading.setDateTime(" ");
                    reading.setReading(crs.getDouble("lectura"));
                    reading.setCurrentReading(crs.getLong("lecturaActual"));
                    reading.setAverageConsumption(crs.getDouble("consumoPromedio"));
                    reading.setStatus("N");
                    reading.setNoveltyDescription(" ");
                    reading.setObservationId(crs.getDouble("idObservacion"));
                    reading.setUseId(crs.getDouble("idUso"));
                    reading.setUseDescription(crs.getString("descUso"));
                    reading.setCausalId(crs.getDouble("idCausa"));
                    reading.setCausalName(crs.getString("causaNombre"));
                    reading.setNoveltyId(crs.getDouble("idNovedad"));
                    reading.setMinPhotoNumber(crs.getString("numMinFoto"));
                    reading.setMaxPhotoNumber(crs.getString("numMaxFoto"));
                    reading.setRegistration(crs.getString("contrato"));
                    reading.setStratumId(crs.getDouble("idEstrato"));
                    reading.setServiceId(crs.getDouble("idServicio"));
                    reading.setConceptId(crs.getDouble("idConcepto"));
                    reading.setBrand(crs.getString("marca"));
                    reading.setLocation(crs.getString("ubicacion"));
                    reading.setReadingType(crs.getString("tipoLectura"));
                    reading.setReadingTypeDescription(crs.getString("descTipoLectura"));
                    reading.setTechnicalStateId(crs.getDouble("idEstadoTecnico"));
                    reading.setTechnicalStateDescription(crs.getString("descEstadoTecnico"));
                    reading.setSubscriber(crs.getString("suscriptor"));
                    reading.setReadingOrderId(crs.getString("idOrdenLectura"));

                    list.add(reading);
                }
            }

            return list;
        }catch (Exception ex) {
            log(TAG, "getReadingsTechnician ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
