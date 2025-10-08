package com.arquitecsoft.ws.businesssuiteapp.integrations.infrastructure.adapters;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.ContainerFile;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetContainerFileResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.UploadFileContainerOutport;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import kong.unirest.Unirest;
import org.apache.commons.io.IOUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Base64;
import java.util.Set;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class UploadFileContainerAdapter implements UploadFileContainerOutport {
    static final String TAG = UploadFileContainerAdapter.class.getSimpleName();

    @Override
    public SetContainerFileResponse uploadFileContainerType1(String urlService, ContainerFile containerFile, String methodName) {
        String jsonString;
        Type listOfTestObject = new TypeToken<SetContainerFileResponse>() {}.getType();
        SetContainerFileResponse setContainerFileResponse = new SetContainerFileResponse(0, "");
        try{

            if (!"".equals(urlService)) {

                Unirest.config().verifySsl(false);

                jsonString = Unirest.post(urlService)
                        .header("Content-Type", "application/json")
                        .body(containerFile)
                        .asString()
                        .getBody();

                if(jsonString != null && !jsonString.isEmpty()) {
                    log(TAG, methodName + " response, " + jsonString);

                    setContainerFileResponse = new Gson().fromJson(jsonString, listOfTestObject);
                    setContainerFileResponse.setErrorId(0);
                } else {
                    String errorMessage = methodName + ", la ejecución del método uploadObjectBase64Post no fue correcta.";
                    log(TAG, " - " + errorMessage);

                    setContainerFileResponse.setErrorId(-1);
                    setContainerFileResponse.setErrorMessage(errorMessage);
                }
            } else {
                String errorMessage = methodName + ", la url del servicio bucket está vacía.";
                log(TAG, " - " + errorMessage);

                setContainerFileResponse.setErrorId(-1);
                setContainerFileResponse.setErrorMessage(errorMessage);
            }
            return setContainerFileResponse;
        }catch (Exception e) {
            log(TAG, "uploadFileContainerType1 ERROR", e);

            throw e;
        }
    }

    @Override
    public SetContainerFileResponse uploadFileContainerType2(String urlService, ContainerFile containerFile,String compartment, String base64) throws Exception {
        SetContainerFileResponse setContainerFileResponse = new SetContainerFileResponse(0, "");

        try{
            String filePath = compartment + containerFile.getFileName();
            File file = new File(filePath);
            if (file.isFile() && file.exists()) {
                log(TAG, "El archivo " + file.getAbsolutePath() + " ya existe, se reemplazará...");
                if (file.delete()) {
                    log(TAG, "Eliminado ok.");
                }
            }
            File f = new File(compartment);
            if (!f.isDirectory() || !f.exists()) {
                throw new Exception("El directorio no existe: " + compartment);
            }
            byte[] byteFile = Base64.getDecoder().decode(base64);
            FileOutputStream output = new FileOutputStream(file);
            IOUtils.write(byteFile, output);

            String permissions = "rwxrwxrwx";
            log(TAG, "Asignando permisos: " + permissions);
            Set<PosixFilePermission> ownerWritable = PosixFilePermissions.fromString(permissions);
            IOUtils.write(byteFile, output);
            Files.setPosixFilePermissions(file.toPath(), ownerWritable);

            log(TAG, "Archivo guardado.");

            setContainerFileResponse.setErrorId(0);
            setContainerFileResponse.setAccessUri(urlService + containerFile.getFileName());
            setContainerFileResponse.setOpcContentMd5("");

            return setContainerFileResponse;
        } catch (Exception e) {
            log(TAG, "uploadFileContainerType2 ERROR", e);
            throw e;
        }
    }
}
