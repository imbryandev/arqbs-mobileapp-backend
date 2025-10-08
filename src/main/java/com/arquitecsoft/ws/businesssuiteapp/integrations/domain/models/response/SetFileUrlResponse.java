package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SetFileUrlResponse {
    private int errorId;
    private String errorMessage;
    private String fileName;
    private long attentionId;
    private int attentionType;

    public SetFileUrlResponse(int errorId, String errorMessage, long attentionId, int attentionType) {
        this.errorId = errorId;
        this.errorMessage = errorMessage;
        this.attentionId = attentionId;
        this.attentionType = attentionType;
    }
}
