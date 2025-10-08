package com.arquitecsoft.ws.businesssuiteapp.integrations.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.SendLogApp;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SendLogAppRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SendLogAppResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.SendLogAppUseCase;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.SendLogAppOutport;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;
import com.arquitecsoft.ws.businesssuiteapp.util.Util;
import com.google.gson.Gson;

import java.util.HashMap;
import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class SendLogAppUseCaseImp implements SendLogAppUseCase {
    static final String TAG = GetBucketUseCaseImp.class.getSimpleName();
    private SendLogAppOutport sendLogAppOutport;

    public SendLogAppUseCaseImp(SendLogAppOutport sendLogAppOutport) {
        this.sendLogAppOutport = sendLogAppOutport;
    }

    @Override
    public SendLogAppResponse sendLogApp(SendLogAppRequest request) throws Exception {
        log(TAG, "sendLogApp request params: " + new Gson().toJson(request));
        try{
            List<SendLogApp> sendLogApp = request.getListSendLogApp();
            if(sendLogApp != null && !sendLogApp.isEmpty()){
                HashMap<String, Parameter> parameterList = sendLogAppOutport.getParamsSendFileByOrder();
                Parameter param = parameterList.get("PATH_WRITE_LOG_ERROR");
                Util.writeJsonToFile(param.getParavava(), "logerrores.log", new Gson().toJson(sendLogApp));
                return sendLogAppOutport.sendLogApp(param.getParavava());
            }else{
                throw new NullPointerException("Null parameters found");
            }
        } catch (Exception ex) {
            log(TAG, "sendLogApp ERROR", ex);
            throw ex;
        }
    }
}
