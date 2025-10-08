package com.arquitecsoft.ws.businesssuiteapp.util.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Location {
    private String coordX;
    private String coordY;
    private String coordZ;
    private String coordsSystem;
}
