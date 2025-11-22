package com.mooi.service.menu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MenuDishBranchDto extends  MenuDishBranchKeyDto{

    private Long idBranch;
    private Boolean indActive;

    public MenuDishBranchDto(Long idBranch, Boolean indActive, Long idMenuDish) {
        super(idMenuDish);
        this.idBranch = idBranch;
        this.indActive = indActive;
    }
}
