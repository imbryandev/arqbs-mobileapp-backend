package com.arquitecsoft.ws.businesssuiteapp.integrations.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.Bucket;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.ContainerFile;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetContainerFileResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.UploadFileContainerRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.SetContainerFileUseCase;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.UploadFileContainerOutport;
import com.google.gson.Gson;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class SetContainerFileUseCaseImp implements SetContainerFileUseCase {

    static final String TAG = SetContainerFileUseCaseImp.class.getSimpleName();

    private static String urlService;
    private static String compartment;
    private static String phoenix;
    private static String tipoBucket;
    private static String base64;
    private UploadFileContainerOutport uploadFileContainerOutport;

    public SetContainerFileUseCaseImp(UploadFileContainerOutport uploadFileContainerOutport) {
        this.uploadFileContainerOutport = uploadFileContainerOutport;
    }

    @Override
    public SetContainerFileResponse uploadFileContainer(UploadFileContainerRequest request) {

        log(TAG, "uploadFileContainer request params: " + new Gson().toJson(request));

        String methodName = "cargarArchivoContenedor";
        SetContainerFileResponse setContainerFileResponse = new SetContainerFileResponse(0, "");

        try {
            ContainerFile containerFile = request.getContainerFile();
            Bucket bucket = request.getBucket();

            if(bucket != null) {

                if(bucket.getType() != null && !"".equals(bucket.getType())) {

                    urlService = bucket.getServiceBucketUrl(); // Bucket

                    if(urlService != null) {
                        urlService = urlService.replace("\u003d", "=").replace("\u0026", "&");
                    }

                    //urlService = "https://arqbuckets-sqa.is.arqbs.com/bucketManagment/uploadObjectBase64Post?idIntegration=19&source=ARQ&target=EPA"; // Bucket SQA
                    //urlService = "https://arqbuckets-prd.is.arqbs.com/bucketManagment/uploadObjectBase64Post?idIntegration=8&source=ARQ&target=EPA"; // Bucket PRD
                    compartment = bucket.getCompartment(); // Local server path
                    phoenix = bucket.getRegion();
                    tipoBucket = bucket.getType();

                    log(TAG, methodName + " Bucket: " + bucket.getBucketId() + " - " + bucket.getDescription() + ", tipo: " + tipoBucket + ", url: " + urlService);

                    containerFile.setNamespace(bucket.getBucketNamespace());
                    containerFile.setBucketName(bucket.getBucketName());
                    containerFile.setPhoenix("PHOENIX".equalsIgnoreCase(phoenix));
                    containerFile.setUrlExpirationTimeHours(bucket.getExpirationHours()); // Mínimo 1 hora o máximo 365*24=8760, para pruebas 12 (Valor en horas número entero)

                    base64 = containerFile.getFileBase64().replace("\r\n", "").replace("\n", "");

                    // Si el tipo de Bucket es 1 se guarda el archivo en Buckets OCI
                    if("1".equals(tipoBucket)) {

                        if (!"".equals(urlService)) {
                            setContainerFileResponse = uploadFileContainerOutport.uploadFileContainerType1(urlService, containerFile, methodName);
                        }
                    }

                    // Si el tipo de Bucket es 2 se guarda el archivo en el host del Weblogic
                    if("2".equals(tipoBucket)) {
                        if (!urlService.trim().endsWith("/")) {
                            urlService += "/";
                        }
                        if (!compartment.trim().endsWith("/")) {
                            compartment += "/";
                        }
                        setContainerFileResponse = uploadFileContainerOutport.uploadFileContainerType2(urlService, containerFile, compartment, base64);
                    }
                } else {
                    String errorMessage = methodName + ", el tipo de bucket no es válido, revisar tabla FIBUCKETS";
                    log(TAG, errorMessage);

                    setContainerFileResponse.setErrorId(-1);
                    setContainerFileResponse.setErrorMessage(errorMessage);
                }

            } else {
                String errorMessage = methodName + ", no hay bucket registrado en la tabla FIBUCKETS";
                log(TAG, errorMessage);

                setContainerFileResponse.setErrorId(-1);
                setContainerFileResponse.setErrorMessage(errorMessage);
            }

        } catch (Exception e) {

            setContainerFileResponse = new SetContainerFileResponse(-1, e.getMessage());

            log(TAG, methodName + " ERROR", e);
            log(TAG, methodName + " ERROR base64" + base64);
        }

        return setContainerFileResponse;
    }
}
