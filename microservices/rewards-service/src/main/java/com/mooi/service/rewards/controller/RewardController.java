package com.mooi.service.rewards.controller;

import com.mooi.service.rewards.dto.RewardsBusinessDto;
import com.mooi.service.rewards.dto.RewardsCatalogoConfigDayDto;
import com.mooi.service.rewards.dto.RewardsDto;
import com.mooi.service.rewards.exception.RewardsException;
import com.mooi.service.rewards.request.RewardsRequest;
import com.mooi.service.rewards.response.RewardsAllResponse;
import com.mooi.service.rewards.response.RewardsResponse;
import com.mooi.service.rewards.service.RewardsService;
import com.mooi.shared.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

@Validated
@RestController
@RequestMapping("/rewards")
public class RewardController {

    @Autowired
    private RewardsService rewardsService;

    /**
     * Crea una recompensa segun los datos proporcionados en
     * {@link RewardsRequest}.
     * @param rewardsRequest datos de la solicitud de recompensa
     * @return respuesta con los datos de la recompensa
     * @throws RewardsException si ocurre un error durante la ejecucion
     */
    @PostMapping("/created")
    public ResponseEntity<ApiResponse<RewardsResponse>> createdRewards(@Validated @RequestBody RewardsRequest rewardsRequest) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.createRewards(rewardsRequest)), HttpStatus.OK);
    }

    /**
     * Consulta todas las recompensas de un negocio por su id y devuelve una lista de recompensas con sus respectivas sucursales.
     * @param idBusiness identificador del negocio
     * @return lista de recompensas asociadas al negocio con sus respectivas sucursales
     * @throws RewardsException si ocurre un error al buscar las recompensas
     */
    @GetMapping("select")
    public ResponseEntity<ApiResponse<List<RewardsAllResponse>>> selectAllRewards(@RequestParam("idBusiness") BigInteger idBusiness) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.selectAllRewards(idBusiness)), HttpStatus.OK);
    }

    /**
     * Returns a list of all rewards configuration days.
     * @return a list of configuration days
     * @throws RewardsException if an error occurs while retrieving the list
     */
    @GetMapping("/configDay")
    public ResponseEntity<ApiResponse<List<RewardsCatalogoConfigDayDto>>> getConfigDayAll() throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.getConfigDayAll()), HttpStatus.OK);
    }

    /**
     * Updates a reward to inactive status.
     * @param rewardsRequest the request data for the reward to update
     * @return the updated reward
     * @throws RewardsException if an error occurs while updating the reward
     */
    @PutMapping("/inactive")
    public ResponseEntity<ApiResponse<RewardsResponse>> updateInactiveRewards(@Validated @RequestBody RewardsRequest rewardsRequest) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.updateInactiveRewards(rewardsRequest)), HttpStatus.OK);
    }

    /**
     * Elimina una recompensa seg n su id.
     * @param idRewards identificador de la recompensa
     * @return respuesta con los datos de la recompensa eliminada
     * @throws RewardsException si ocurre un error durante la ejecuci n
     */
    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<RewardsResponse>> deleteRewards(@RequestParam("idRewards") BigInteger idRewards) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.deleteRewards(idRewards)), HttpStatus.OK);
    }

    /**
     * Returns a list of branches associated with a business by its id.
     * @param idBusiness the id of the business
     * @return a list of branches associated with the business
     * @throws RewardsException if an error occurs while retrieving the list
     */
    @GetMapping("/branches")
    public ResponseEntity<ApiResponse<List<RewardsBusinessDto>>> selectBranchesByIdBusiness(@RequestParam("idBusiness") String idBusiness) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.buscarBranchesByIdBusiness(idBusiness)), HttpStatus.OK);
    }

    /**
     * Updates a reward with the given information.
     * @param rewardsRequest the request data for the reward to update
     * @return the updated reward
     * @throws RewardsException if an error occurs while updating the reward
     */
    @PutMapping("/update")
    public ResponseEntity<ApiResponse<RewardsResponse>> updateRewards(@Validated @RequestBody RewardsRequest rewardsRequest) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.updateRewards(rewardsRequest)), HttpStatus.OK);
    }

   @GetMapping(value = "/image-qr", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> createQRCode(@RequestParam("idRewards") BigInteger idRewards) throws RewardsException {
     return  ResponseEntity
               .ok()
               .contentType(MediaType.IMAGE_PNG)
               .body(rewardsService.createQRCode(idRewards));
    }

    @GetMapping("/select-rewards-id")
    public ResponseEntity<ApiResponse<RewardsDto>> selectAllRewardsByIdBranch(@RequestParam("idReward") BigInteger idReward) throws RewardsException {
        return new ResponseEntity<>(new ApiResponse<>(rewardsService.getRewardsById(idReward)), HttpStatus.OK);
    }
}
