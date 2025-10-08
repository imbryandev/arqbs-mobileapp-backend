package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models;

public class ContainerFile {
    private String namespace;
    private String bucketName;
    private String fileName;
    private boolean phoenix;
    private String urlExpirationTimeHours;
    private String fileBase64;

    private long attentionId;
    private int attentionType;

    public ContainerFile(String fileName, String fileBase64) {
        this.fileName = fileName;
        this.fileBase64 = fileBase64;
    }

    public ContainerFile(String namespace, String bucketName, String fileName, boolean phoenix, String urlExpirationTimeHours, String fileBase64, long attentionId, int attentionType) {
        this.namespace = namespace;
        this.bucketName = bucketName;
        this.fileName = fileName;
        this.phoenix = phoenix;
        this.urlExpirationTimeHours = urlExpirationTimeHours;
        this.fileBase64 = fileBase64;
        this.attentionId = attentionId;
        this.attentionType = attentionType;
    }

    public ContainerFile() {
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public boolean isPhoenix() {
        return phoenix;
    }

    public void setPhoenix(boolean phoenix) {
        this.phoenix = phoenix;
    }

    public String getUrlExpirationTimeHours() {
        return urlExpirationTimeHours;
    }

    public void setUrlExpirationTimeHours(String urlExpirationTimeHours) {
        this.urlExpirationTimeHours = urlExpirationTimeHours;
    }

    public String getFileBase64() {
        return fileBase64;
    }

    public void setFileBase64(String fileBase64) {
        this.fileBase64 = fileBase64;
    }

    public long getAttentionId() {
        return attentionId;
    }

    public void setAttentionId(long attentionId) {
        this.attentionId = attentionId;
    }

    public int getAttentionType() {
        return attentionType;
    }

    public void setAttentionType(int attentionType) {
        this.attentionType = attentionType;
    }
}
