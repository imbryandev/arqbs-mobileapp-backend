package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.WarehouseItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetWarehousesByActivityOutport;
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
public class GetWarehousesByActivityAdapter implements GetWarehousesByActivityOutport {
    static final String TAG = GetWarehousesByActivityAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<WarehouseItem> getWarehousesByActivity(String activityId) throws Exception {
        EntityManager em = null;
        List<WarehouseItem> list = new ArrayList<>();
        WarehouseItem warehouseItem;

        try{
            em = emf.createEntityManager();

            StoredProcedureQuery query = em.createStoredProcedureQuery("PKG_INTEBUSINESSSUITEAPP.prc_getBodegasByActividad");
            query.registerStoredProcedureParameter("inuIdActividad", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("ocuBodegasActividad", void.class, ParameterMode.REF_CURSOR);
            query.registerStoredProcedureParameter("v_code", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("v_errm", String.class, ParameterMode.OUT);

            query.setParameter("inuIdActividad", activityId);

            query.execute();

            int v_code = (int) query.getOutputParameterValue("v_code");
            String v_errm = (String) query.getOutputParameterValue("v_errm");

            if (v_code != 0) {
                throw new Exception("Stored procedure: " + v_errm);
            }

            ResultSet rs = (ResultSet) query.getOutputParameterValue("ocuBodegasActividad");
            if (rs != null) {
                CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
                crs.populate(rs);
                // Log the entire result set
                log(TAG, "Result getWarehousesByActivity: " + resultSetToJson(crs));
                // Reset the cursor to the beginning
                crs.beforeFirst();

                while (crs.next()) {
                    warehouseItem = new WarehouseItem();
                    warehouseItem.setWarehouseId(crs.getLong("idBodega"));
                    warehouseItem.setWarehouseName(crs.getString("nombreBodega"));
                    warehouseItem.setItemId(crs.getLong("idItem"));
                    warehouseItem.setCompanyId(crs.getLong("idEmpresa"));
                    warehouseItem.setCompanyName(crs.getString("nombreEmpresa"));
                    warehouseItem.setConcChargeId(crs.getLong("idConcCobro"));
                    warehouseItem.setConceptName(crs.getString("nombreConcepto"));
                    warehouseItem.setActivityId(Long.parseLong(activityId));

                    list.add(warehouseItem);
                }
            }

            return list;
        }catch (Exception ex) {
            log(TAG, "getWarehousesByActivity ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
