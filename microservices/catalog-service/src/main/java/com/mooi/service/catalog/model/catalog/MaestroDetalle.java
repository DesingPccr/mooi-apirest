package com.mooi.service.catalog.model.catalog;

import com.mooi.shared.enums.StatusEnum;
//import com.mooi.shared.enums.StatusEnumConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "maestro_det", schema = "catalog")
public class MaestroDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "maestro_id")
    private Long maestroId;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
//    @Convert(converter = StatusEnumConverter.class)
    @Column(name = "status", columnDefinition = "shared.status_enum")
    private StatusEnum status;
}
