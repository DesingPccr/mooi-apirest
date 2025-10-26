package com.mooi.service.rewards.service;

import com.mooi.service.rewards.exception.RewardsException;
import com.mooi.service.rewards.request.RewardsRequest;
import com.mooi.service.rewards.response.RewardsResponse;
import org.springframework.stereotype.Service;

@Service
public class RewardsService {


    /**
     * Ejecuta la creacion de recompensas segun los datos proporcionados en
     * {@link RewardsRequest}.
     *
     * @param request datos de la solicitud de recompensas
     * @return respuesta con los datos de la recompensa
     * @throws RewardsException si ocurre un error durante la ejecucion
     */
    public RewardsResponse createRewards(RewardsRequest request) throws RewardsException {
        return RewardsResponse.builder().build();
    }
}
