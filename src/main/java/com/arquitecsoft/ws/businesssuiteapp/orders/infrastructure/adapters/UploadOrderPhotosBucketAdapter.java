package com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.integrations.application.services.IntegrationsService;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.Bucket;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.ContainerFile;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SetContainerFileInfoRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.UploadFileContainerRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetContainerFileResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.UploadOrderPhotosBucketOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.enums.AttentionEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

@Component
public class UploadOrderPhotosBucketAdapter implements UploadOrderPhotosBucketOutport {
    static final String TAG = UploadOrderPhotosBucketAdapter.class.getSimpleName();
    @Autowired
    private IntegrationsService integrationsService;

    public UploadOrderPhotosBucketAdapter(IntegrationsService integrationsService) {
        this.integrationsService = integrationsService;
    }

    @Override
    public SetFileUrlResponse uploadPhotoBucket(long orderId, String fileName, String foto, String methodName) throws Exception {
        SetFileUrlResponse setFileUrlResponse;

        try {
            Bucket bucket = integrationsService.getBucket();
            ContainerFile containerFile = new ContainerFile(fileName, foto);

            if(bucket == null) {
                throw new Exception(methodName + ", no hay bucket registrado en la tabla FIBUCKETS.");
            }

            UploadFileContainerRequest uploadFileContainerRequest = new UploadFileContainerRequest(containerFile, bucket);
            SetContainerFileResponse setContainerFileResponse = integrationsService.uploadFileContainer(uploadFileContainerRequest);

            if(setContainerFileResponse != null) {
                String urlAccess = setContainerFileResponse.getAccessUri();

                if(!"".equalsIgnoreCase(urlAccess) && urlAccess != null) {
                    SetContainerFileInfoRequest setContainerFileInfoRequest = new SetContainerFileInfoRequest(
                            orderId,
                            AttentionEnum.getAttentionEnumById(1).getCode(),
                            fileName,
                            urlAccess,
                            setContainerFileResponse.getOpcContentMd5(),
                            bucket.getBucketId());

                    setFileUrlResponse = integrationsService.setContainerFileInfo(setContainerFileInfoRequest);
                }else{
                    setFileUrlResponse = new SetFileUrlResponse(-1, "urlAccess is null", 0L, 0);
                }
            }else{
                setFileUrlResponse = new SetFileUrlResponse(-1, "setFileUrlResponse is null", 0L, 0);
            }

        }catch (Exception e){
            log(TAG, "Error uploadPhotoBucket: " + e);
            throw e;
        }
        return setFileUrlResponse;
    }
}
