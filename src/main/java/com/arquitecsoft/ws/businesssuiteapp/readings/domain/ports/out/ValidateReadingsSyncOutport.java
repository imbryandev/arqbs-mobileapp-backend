package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;

public interface ValidateReadingsSyncOutport {
    GenericResponse validateReadingsSync(Double periodId, Long technicianId);
}
