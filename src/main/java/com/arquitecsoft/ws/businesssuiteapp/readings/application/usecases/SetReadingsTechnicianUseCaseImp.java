package com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.readings.application.services.ReadingService;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.SetReadingsTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.UploadReadingPhotosBucketRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.response.SetReadingsResponse;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in.SetReadingsTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.SetReadingsTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.enums.AttentionEnum;
import com.google.gson.Gson;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class SetReadingsTechnicianUseCaseImp implements SetReadingsTechnicianUseCase {
    static final String TAG = SetReadingsTechnicianUseCaseImp.class.getSimpleName();
    private SetReadingsTechnicianOutport setReadingsTechnicianOutport;
    public ReadingService readingService;

    public SetReadingsTechnicianUseCaseImp(SetReadingsTechnicianOutport setReadingsTechnicianOutport) {
        this.setReadingsTechnicianOutport = setReadingsTechnicianOutport;
    }

    @Override
    public SetReadingsResponse setReadingsTechnician(SetReadingsTechnicianRequest request) throws Exception {
        log(TAG, "setReadingsTechnician request params: " + new Gson().toJson(request));
        String methodName = "setReadingsTechnician";

        try{
            Reading reading = request.getReading();
            if(reading != null){
                SetReadingsResponse setReadingsResponse = setReadingsTechnicianOutport.setReadingsTechnician(reading);
                //Fotos
                SetFileUrlResponse setFileUrlResponse;
                int contImage = 0;

                //Verifica si se deben enviar imagenes de las órdenes al directorio
                for (String foto : reading.getPhoto()) {
                    if (setReadingsResponse.getErrorCode() == 0 && !foto.equalsIgnoreCase("NULL")) {

                        contImage++;
                        String fileName = "img_" + AttentionEnum.getAttentionEnumById(2).getName() + "_" + reading.getReadingId() + "_" + contImage + ".jpg";
                        UploadReadingPhotosBucketRequest updPhotoRequest = new UploadReadingPhotosBucketRequest(reading.getReadingId(), fileName, foto, methodName);
                        setFileUrlResponse = readingService.uploadPhotosBucket(updPhotoRequest);

                        if(setFileUrlResponse != null && setFileUrlResponse.getErrorId() == 0) {
                            log(TAG, "Upload image " + contImage + " successfully");
                        }else{
                            log(TAG, "Upload image " + contImage + " failed");
                        }
                    }
                }
                return setReadingsResponse;
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch(Exception e){
            log(TAG, "setReadingsTechnician ERROR", e);
            throw e;
        }
    }
}
