package com.arquitecsoft.ws.businesssuiteapp.integrations.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.Bucket;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.GetBucketUseCase;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.GetBucketOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.DbManager;
import com.arquitecsoft.ws.businesssuiteapp.util.Util;
import com.google.gson.Gson;

import javax.xml.ws.WebServiceContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetBucketUseCaseImp implements GetBucketUseCase {
    static final String TAG = GetBucketUseCaseImp.class.getSimpleName();
    private GetBucketOutport getBucketOutport;

    public GetBucketUseCaseImp(GetBucketOutport getBucketOutport) {
        this.getBucketOutport = getBucketOutport;
    }

    @Override
    public Bucket getBucket() throws Exception {
        try {
            return getBucketOutport.getBucket();
        } catch (Exception ex) {
            log(TAG, "getBucket ERROR", ex);
            throw ex;
        }
    }
}
