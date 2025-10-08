package com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.GetOrdersTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.Util;
import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.StoredProcedureQuery;
import jakarta.persistence.ParameterMode;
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
public class GetOrdersTechnicianAdapter implements GetOrdersTechnicianOutport {
    static final String TAG = GetOrdersTechnicianAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;

    @Override
    public List<Order> getOrdersTechnician(String technicianId) throws Exception {
        EntityManager em = null;
        List<Order> list = new ArrayList<>();

        try {
            em = emf.createEntityManager();

            // Prepare the stored procedure call using native query
            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getOrdenesTecnico");

            // Register the parameters
            query.registerStoredProcedureParameter("inuIdTecnico", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuOrdenesTecnico", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            // Set input parameters
            query.setParameter("inuIdTecnico", technicianId);

            // Execute the query
            query.execute();

            // Retrieve the output parameters
            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            // Get the result set from the cursor
            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuOrdenesTecnico");

            if(rs != null){

                // Create a CachedRowSet from the ResultSet
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getOrdersTechnician: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    Order order = new Order();
                    order.setProductId(crs.getLong("idProducto"));
                    order.setMedPointId(crs.getLong("idPuntoMedi"));
                    order.setOrderId(crs.getLong("idOrden"));
                    order.setOtStatusId(crs.getLong("idEstadoOt"));
                    order.setWorkTeamId(crs.getLong("idEquiTrabajo"));
                    order.setTechnicianId(Long.parseLong(technicianId));
    //                order.setAssignedUserId();
                    order.setCreationDate(crs.getString("fechaCreacion"));
                    order.setAddress(crs.getString("direccion"));
                    order.setNeighborhood(crs.getString("barrio"));
                    order.setRegistry(crs.getString("matricula"));
                    order.setMeterId(crs.getString("medidor"));
                    order.setActivityId(crs.getLong("idActividad"));
                    order.setActivityDesc(crs.getString("descActividad"));
                    order.setTransactId(crs.getLong("idTramite"));
                    order.setLastTransactId(crs.getLong("idTramiteAnterior"));
                    order.setCausalId(crs.getLong("idCausal"));
                    order.setObservation(crs.getString("observacion"));
                    order.setExecDate(crs.getString("fechaEjecucion"));
                    order.setEndExecDate(crs.getString("fechaFinEjecucion"));
                    order.setCausaId(crs.getLong("idCausa"));
                    order.setCausalDesc(crs.getString("descCausal"));
                    order.setCausalType(crs.getString("tipoCausal"));
                    order.setRouteId(crs.getString("ruta"));
                    order.setSubscriber(crs.getString("suscriptor"));
                    order.setLastReading(crs.getString("ultimaLectura"));
                    order.setLegCausal(crs.getString("causalLeg"));
                    order.setConsecutive(crs.getString("radicado"));
                    order.setTransactTypeId(crs.getString("idTipoTramite"));
                    order.setActivityType(crs.getString("tipoActividad"));
                    order.setMaxDues(crs.getInt("numMaxCuotas"));
                    order.setAttentionId(crs.getLong("idAtencion"));
                    order.setMinPhotos(crs.getString("numMinFoto"));
                    order.setPhotos(new ArrayList<>());

                    list.add(order);
                }
            }else{
                list = new ArrayList<>();
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getOrdersTechnician ERROR", ex);
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
}

