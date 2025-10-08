package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.SendLogApp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SendLogAppRequest {
    List<SendLogApp> listSendLogApp;
}
