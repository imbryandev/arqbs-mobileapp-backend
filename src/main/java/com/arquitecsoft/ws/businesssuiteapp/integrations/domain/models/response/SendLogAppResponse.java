package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SendLogAppResponse {
    public int errorId;
    public String errorMessage;
    public String url;

    public SendLogAppResponse(int errorId, String errorMessage) {
        this.errorId = errorId;
        this.errorMessage = errorMessage;
    }
}
