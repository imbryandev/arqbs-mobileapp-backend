package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetItemsAdditionalDataOutport;
import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class GetItemsAdditionalDataAdapter implements GetItemsAdditionalDataOutport {
    static final String TAG = GetAdditionalDataByActivityAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<AdditionalDataItem> getItemsAdditionalData(String query) {
        EntityManager em = null;
        List<AdditionalDataItem> list = new ArrayList<>();
        AdditionalDataItem additionalDataItem;

        try {
            em = emf.createEntityManager();

            Query q = em.createNativeQuery(
                    query,
                    Object.class
            );

            List<Object[]> results = q.getResultList();

            // Imprimir los resultados
            for (Object[] row : results) {
                System.out.println("getItemsAdditionalData row: " + new Gson().toJson(row));
                additionalDataItem = new AdditionalDataItem();
                additionalDataItem.setAdditionalDataItemId(String.valueOf(row[0]));
                additionalDataItem.setAdditionalDataItemDesc(String.valueOf(row[1]));

                list.add(additionalDataItem);
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getAdditionalDataByActivity ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
