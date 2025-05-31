package com.mooi.service.catalog.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaisPublicDto {
    private Long id;
    private String nombre;
    private String locale;
    private String divisa;
    private String phoneCode;

    // Getters y setters
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getNombre() { return nombre; }
//    public void setNombre(String nombre) { this.nombre = nombre; }
//
//    public String getLocale() { return locale; }
//    public void setLocale(String locale) { this.locale = locale; }
//
//    public String getDivisa() { return divisa; }
//    public void setDivisa(String divisa) { this.divisa = divisa; }
//
//    public String getPhoneCode() { return phoneCode; }
//    public void setPhoneCode(String phoneCode) { this.phoneCode = phoneCode; }
}

