package com.mooi.service.catalog.service.catalog;

import com.mooi.service.catalog.dto.catalog.MaestroDetalleDto;
import com.mooi.service.catalog.dto.catalog.PreferenciaDto;
import com.mooi.service.catalog.dto.catalog.PreferenciaFlatDto;
import com.mooi.service.catalog.dto.location.CountryDto;
import com.mooi.service.catalog.mapper.catalog.PreferenciaMapper;
import com.mooi.service.catalog.model.catalog.Preferencia;
import com.mooi.service.catalog.repository.catalog.PreferenciaRepository;
import com.mooi.shared.constants.PreferencesConstants;
import com.mooi.shared.constants.StatusConstants;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PreferenciaService {
    private final PreferenciaRepository preferenciaRepository;
    private final PreferenciaMapper preferenciaMapper;
    private static final Logger logger = LoggerFactory.getLogger(PreferenciaService.class);

    public PreferenciaService(PreferenciaRepository preferenciaRepository, PreferenciaMapper preferenciaMapper) {
        this.preferenciaRepository = preferenciaRepository;
        this.preferenciaMapper = preferenciaMapper;
    }

//    public List<PreferenciaDto> getPublic() {
//        return PreferenciaMapper.toPublicDtoList(preferenciaRepository.findByStatus(StatusConstants.ACTIVE));
//    }

    public List<PreferenciaDto> getPublic() {
        List<PreferenciaFlatDto> flatList = preferenciaRepository.findPreferenciasConItems(PreferencesConstants.NEGOCIO);
        logger.info("PreferenciaService.getPublic() - flatList size: {}", flatList.size());
        logger.info(flatList.toString());

        Map<Long, PreferenciaDto> map = new LinkedHashMap<>();

        for (PreferenciaFlatDto row : flatList) {
            PreferenciaDto pref = map.computeIfAbsent(row.preferenciaId(), id ->
                    new PreferenciaDto(
                            row.preferenciaId(),
                            row.question(),
                            row.profileStatus(),
                            row.multipleSelection(),
                            StatusConstants.ACTIVE,
                            row.preferenciaGuid(),
                            new ArrayList<>()
                    )
            );

            pref.getItems().add(new MaestroDetalleDto(
                    row.itemId(),
                    row.maestroId(),
                    row.itemNombre(),
                    row.itemDescripcion(),
                    row.status()
            ));
        }

        return new ArrayList<>(map.values());
    }


    public List<PreferenciaDto> getPrivate() {
        return preferenciaRepository.findAllPrivate();
    }

    public PreferenciaDto create(PreferenciaDto dto) {
        Preferencia preferencia = new Preferencia();
        preferencia.setQuestion(dto.getQuestion());
        preferencia.setProfileStatus(dto.getProfileStatus());
        preferencia.setMultipleSelection(dto.getMultipleSelection());
        preferencia.setStatus(dto.getStatus());
        preferencia.setMaestro(dto.getMaestro());

        Preferencia saved = preferenciaRepository.save(preferencia);
        return preferenciaMapper.toPrivateDto(saved);
    }

    public void update(UUID guid, PreferenciaDto dto) {
        var preferencia = preferenciaRepository.findByGuid(guid);
        if (preferencia == null) {
            throw new EntityNotFoundException("Preferencia not found with guid: " + guid);
        }
        preferenciaMapper.updateEntityFromDto(dto, preferencia);
        preferenciaRepository.save(preferencia);
    }
}
