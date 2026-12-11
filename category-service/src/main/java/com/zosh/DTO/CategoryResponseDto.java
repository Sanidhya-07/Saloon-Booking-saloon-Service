package com.zosh.DTO;

import lombok.Data;

@Data
public class CategoryResponseDto {

    private Long id;

    private String name;

    private String images;

    private Long saloonId;
}
