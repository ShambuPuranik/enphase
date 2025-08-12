package com.enphase.program.program_manager.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgramManagerDTO {
    private Long id;
    private String name;
    private String description;

}
