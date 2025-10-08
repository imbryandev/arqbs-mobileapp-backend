package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Novelty;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Observation;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out.GetNoveltiesOutport;
import com.google.gson.Gson;
import jakarta.persistence.*;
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
public class GetNoveltiesAdapter implements GetNoveltiesOutport {
    static final String TAG = GetNoveltiesAdapter.class.getSimpleName();
    @Autowired
    private EntityManagerFactory emf;
    @Override
    public List<Novelty> getNovelties() throws Exception {
        EntityManager em = null;
        List<Novelty> list = new ArrayList<>();
        Novelty novelty;

        try {
            em = emf.createEntityManager();

            String query = "SELECT * FROM lecnovedadmedi WHERE idnovedadmedi<>-1";

            Query q = em.createNativeQuery(
                    query,
                    Object.class
            );

            List<Object[]> results = q.getResultList();

            for (Object[] row : results) {
                System.out.println("getNovelties row: " + new Gson().toJson(row));
                novelty = new Novelty();
                novelty.setNoveltyId(Double.parseDouble(String.valueOf(row[0])));
                novelty.setDescription((String) row[1]);

                list.add(novelty);
            }

            return list;
        } catch (Exception ex) {
            log(TAG, "getObservations ERROR", ex);
            throw ex;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}
