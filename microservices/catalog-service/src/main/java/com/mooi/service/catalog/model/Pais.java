package com.mooi.service.catalog.model;


import jakarta.persistence.*;

@Entity
@Table(name = "mae_pais")
public class Pais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "n_pais")
    private Long id;

    @Column(name = "x_pais")
    private String nombre;

    @Column(name = "x_locale_name")
    private String locale;

    @Column(name = "x_divisa")
    private String divisa;

    @Column(name = "x_phone_code")
    private String phoneCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getDivisa() {
        return divisa;
    }

    public void setDivisa(String divisa) {
        this.divisa = divisa;
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }
}
