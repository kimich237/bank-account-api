package com.kimich.banck_account.exceptions;

public class NotFoundApiException extends RuntimeException {

    private String ressource;
    private String field;
    private Object value;
    
    //POST/COMMENT/TAG not found with field: 12
    public NotFoundApiException( String ressource, String field,  Object value) {
        super(String.format("%s not found with %s: %s",  ressource,field,  value ));
        this.ressource = ressource;
        this.field = field;
        this.value = value;
    }

}
