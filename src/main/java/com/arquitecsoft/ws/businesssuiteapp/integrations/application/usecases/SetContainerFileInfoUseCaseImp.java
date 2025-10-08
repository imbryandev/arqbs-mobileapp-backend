package com.arquitecsoft.ws.businesssuiteapp.integrations.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SetContainerFileInfoRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.SetContainerFileInfoUseCase;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.SetContainerFileInfoOutport;
import com.google.gson.Gson;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class SetContainerFileInfoUseCaseImp implements SetContainerFileInfoUseCase {
    static final String TAG = SetContainerFileInfoUseCaseImp.class.getSimpleName();
    private SetContainerFileInfoOutport setContainerFileInfoOutport;

    public SetContainerFileInfoUseCaseImp(SetContainerFileInfoOutport setContainerFileInfoOutport) {
        this.setContainerFileInfoOutport = setContainerFileInfoOutport;
    }

    @Override
    public SetFileUrlResponse setContainerFileInfo(SetContainerFileInfoRequest request) throws Exception {
        log(TAG, "setContainerFileInfo request params: " + new Gson().toJson(request));
        try{
            Long identity = request.getIdentity();
            Integer identityType = request.getIdentityType();
            String fileName = request.getFileName();
            String url = request.getUrl();
            String checkSum = request.getCheckSum();
            Integer bucketId = request.getBucketId();

            if(
                identity != null &&
                identityType != null &&
                fileName != null && !fileName.isEmpty() &&
                checkSum != null && !checkSum.isEmpty() &&
                url != null && !url.isEmpty() &&
                bucketId != null
            ){
                return setContainerFileInfoOutport.setContainerFileInfo(identity, identityType, fileName, url, checkSum, bucketId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch(Exception e) {
            log(TAG, "setContainerFileInfo ERROR", e);
            throw e;
        }
    }
}
