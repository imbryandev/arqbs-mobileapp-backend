package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetSerialsByItemWarehouseTechnicianAttentionOutport;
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
public class GetSerialsByItemWarehouseTechnicianAttentionAdapter implements GetSerialsByItemWarehouseTechnicianAttentionOutport {
    static final String TAG = GetSerialsByItemWarehouseTechnicianAttentionAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<SerialItem> getSerialsByItemWarehouseTechnicianAttention(String itemId, String warehouseId, String technicianId, String attentionId) throws Exception {
        EntityManager em = null;
        List<SerialItem> list = new ArrayList<>();
        SerialItem serialItem;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getSerialesByItemByBodegaByTecnicoByAtencion");
            query.registerStoredProcedureParameter("inuidItem", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuidBodega", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdTecnico", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("inuIdAtencion", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuSeriales", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuidItem", itemId);
            query.setParameter("inuidBodega", warehouseId);
            query.setParameter("inuIdTecnico", technicianId);
            query.setParameter("inuIdAtencion", attentionId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuSeriales");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getSerialsByItemWarehouseTechnicianAttention: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    serialItem = new SerialItem();
                    serialItem.setItemId(crs.getLong("idItem"));
                    serialItem.setTechnicianId(crs.getLong("idTecnico"));
                    serialItem.setSerial(crs.getString("serial"));
                    serialItem.setIdItWarehouseItem(crs.getInt("idItBodegaItem"));
                    serialItem.setAttentionId(crs.getInt("idAtencion"));

                    list.add(serialItem);
                }
            }

            return list;
        }catch (Exception ex) {
            log(TAG, "getSerialsByItemWarehouseTechnicianAttention ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
