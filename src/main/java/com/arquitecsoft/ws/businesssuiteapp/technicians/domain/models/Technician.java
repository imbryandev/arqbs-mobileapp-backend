package com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Technician {
    public long technicianId;
    public long userId;
    public String user;
    public String technicianName;
    public String technicianIdent;
    public String technicianPhone;
    public String technicianEmail;
    public boolean technicianSessionStatus; // Estado de la sesión del técnico en la App.
    public int errorId;
    public String errorMessage;
}
