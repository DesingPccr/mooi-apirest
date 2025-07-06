package com.mooi.service.catalog.dto.catalog;

import com.mooi.service.catalog.model.catalog.Maestro;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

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

    public PreferenciaDto() { }

    public PreferenciaDto(Long id, Long maestroId, String maestroName, Maestro maestro, String question, String profileStatus, Boolean multipleSelection, UUID guid, String status) {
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
}
