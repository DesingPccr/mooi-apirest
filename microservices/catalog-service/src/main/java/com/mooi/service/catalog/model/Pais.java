package com.mooi.service.catalog.model;


import jakarta.persistence.*;

@Entity
@Table(name = "countries", schema = "location")
public class Pais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String nombre;

    @Column(name = "locale_name")
    private String locale;

    @Column(name = "abbreviation")
    private String abreviatura;

    @Column(name = "currency")
    private String divisa;

    @Column(name = "currency_symbol")
    private String divisaSimbolo;

    @Column(name = "phone_code")
    private String phoneCode;

    @Column(name = "nationality")
    private String nacionalidad;

    @Column(name = "launch_status")
    private String lanzamiento;

    @Column(name = "status")
    private String estado;

    public Long getId() {
        return id;
    }

    public void setId(Long value) {
        this.id = value;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String value) {
        this.nombre = value;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String value) {
        this.locale = value;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String value) {
        this.abreviatura = value;
    }

    public String getDivisa() {
        return divisa;
    }

    public void setDivisa(String value) {
        this.divisa = value;
    }

    public String getDivisaSimbolo() {
        return divisaSimbolo;
    }

    public void setDivisaSimbolo(String value) {
        this.divisaSimbolo = value;
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String value) {
        this.phoneCode = value;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String value) {
        this.nacionalidad = value;
    }

    public String getLanzamiento() {
        return lanzamiento;
    }

    public void setLanzamiento(String value) {
        this.lanzamiento = value;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String value) {
        this.estado = value;
    }
}