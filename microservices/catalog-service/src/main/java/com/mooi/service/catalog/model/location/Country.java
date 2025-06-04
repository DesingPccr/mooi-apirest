package com.mooi.service.catalog.model.location;

import com.mooi.shared.enums.StatusEnum;
//import com.mooi.shared.enums.StatusEnumConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "countries", schema = "location")
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "locale_name")
    private String localeName;

    @Column(name = "abbreviation")
    private String abbreviation;

    @Column(name = "currency")
    private String currency;

    @Column(name = "currency_symbol")
    private String currencySymbol;

    @Column(name = "phone_code")
    private String phoneCode;

    @Column(name = "nationality")
    private String nationality;

    @Column(name = "launch_status")
    private String launchStatus;

    @Enumerated(EnumType.STRING)
//    @Convert(converter = StatusEnumConverter.class)
    @Column(name = "status", columnDefinition = "shared.status_enum")
    private StatusEnum status;
}
