package com.mooi.service.rewards.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mooi.service.rewards.dto.RewardsKeyDto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serial;

@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RewardsResponse extends RewardsKeyDto {
    @Serial
    private static final long serialVersionUID = -2211227840210303838L;
}
