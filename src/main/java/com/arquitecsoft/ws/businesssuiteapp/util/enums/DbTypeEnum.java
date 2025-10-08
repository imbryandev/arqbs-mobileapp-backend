package com.arquitecsoft.ws.businesssuiteapp.util.enums;

public enum DbTypeEnum {

    DB(1, "DB", "DB antigua"),
    DB_LB(2, "DB_LB", "DB Línea Base"),
    DB_V5(3, "DB_V5", "DB Línea Base v5.0"),
    DB_V5_OLS(4, "DB_V5_OLS", "DB Línea Base v5.0 OLS")
    ;

    private int code;
    private String name;
    private String description;

    DbTypeEnum(int code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }

    public int getCode() {
        return code;
    }
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public static DbTypeEnum getDbEnumById(int codigo) {
        for(DbTypeEnum value: values()) {
            if(value.getCode() == codigo) {
                return value;
            }
        }
        return null;
    }

}
