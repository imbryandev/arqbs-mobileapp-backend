package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response;

import com.google.gson.annotations.SerializedName;

public class SetContainerFileResponse {
    private String etag;
    @SerializedName("last-modified")
    private String lastModified;
    @SerializedName("opc-content-md5")
    private String opcContentMd5;
    private String accessUri;

    public int errorId;
    public String errorMessage;

    public SetContainerFileResponse(int errorId, String errorMessage) {
        this.errorId = errorId;
        this.errorMessage = errorMessage;
    }

    public SetContainerFileResponse(String etag, String lastModified, String opcContentMd5, String accessUri, int errorId, String errorMessage) {
        this.etag = etag;
        this.lastModified = lastModified;
        this.opcContentMd5 = opcContentMd5;
        this.accessUri = accessUri;
        this.errorId = errorId;
        this.errorMessage = errorMessage;
    }

    public SetContainerFileResponse() {
    }

    public String getEtag() {
        return etag;
    }

    public void setEtag(String etag) {
        this.etag = etag;
    }

    public String getLastModified() {
        return lastModified;
    }

    public void setLastModified(String lastModified) {
        this.lastModified = lastModified;
    }

    public String getOpcContentMd5() {
        return opcContentMd5;
    }

    public void setOpcContentMd5(String opcContentMd5) {
        this.opcContentMd5 = opcContentMd5;
    }

    public String getAccessUri() {
        return accessUri;
    }

    public void setAccessUri(String accessUri) {
        this.accessUri = accessUri;
    }

    public int getErrorId() {
        return errorId;
    }

    public void setErrorId(int errorId) {
        this.errorId = errorId;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
