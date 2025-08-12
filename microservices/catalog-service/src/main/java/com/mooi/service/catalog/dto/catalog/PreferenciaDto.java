package com.mooi.service.catalog.dto.catalog;

import com.mooi.service.catalog.model.catalog.Maestro;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class PreferenciaDto {
    private Long id;
    private Long maestroId;
    private String maestroName;
    private Maestro maestro;
    private String question;
    private String profileStatus;
    private Boolean multipleSelection;
    private String status;
    private UUID guid;
    List<MaestroDetalleDto> items;

    public PreferenciaDto() { }


    public PreferenciaDto(Long id, Long maestroId, String maestroName, Maestro maestro, String question, String profileStatus, Boolean multipleSelection,  String status, UUID guid) {
        this.id = id;
        this.maestroId = maestroId;
        this.maestroName = maestroName;
        this.maestro = maestro;
        this.question = question;
        this.profileStatus = profileStatus;
        this.multipleSelection = multipleSelection;
        this.status = status;
        this.guid = guid;
    }

    public PreferenciaDto(Long id,  String question, String profileStatus, Boolean multipleSelection,  String status, UUID guid, List<MaestroDetalleDto> items) {
        this.id = id;
        this.question = question;
        this.profileStatus = profileStatus;
        this.multipleSelection = multipleSelection;
        this.status = status;
        this.guid = guid;
        this.items = new ArrayList<>(); // <- importante
    }

}
