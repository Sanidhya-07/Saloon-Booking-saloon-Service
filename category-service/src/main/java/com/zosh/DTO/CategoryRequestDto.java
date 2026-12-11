package com.zosh.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryRequestDto {

    @NotBlank(message = "Category name is required")
    private String name;

    private String images;

    @NotNull(message = "Saloon ID is required")
    private Long saloonId;

}
