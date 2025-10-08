/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.arquitecsoft.ws.businesssuiteapp.util.enums;

/**
 *
 * @author ARQ-Estebands
 */
public enum AttentionEnum {
    
    //Atenciones
    ORDEN(1, "Orden"),
    LECTURA(2, "Lectura");

    private int code;
    private String name;

    AttentionEnum(int code, String name) {
        this.code = code;
        this.name = name;
    }

    public int getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    
    public static AttentionEnum getAttentionEnumById(int codigo) {
        for(AttentionEnum value: values()) {
            if(value.getCode() == codigo) {
                return value;
            }
        }
        return null;
    }
}
