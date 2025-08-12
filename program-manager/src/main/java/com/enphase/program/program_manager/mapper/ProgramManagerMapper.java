package com.enphase.program.program_manager.mapper;

import com.enphase.program.program_manager.domain.ProgramManager;
import com.enphase.program.program_manager.dto.ProgramManagerDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProgramManagerMapper{


    ProgramManagerDTO toDto(ProgramManager entity);

    ProgramManager toEntity(ProgramManagerDTO dto);

    List<ProgramManagerDTO> toDtoList(List<ProgramManager> entities);

    List<ProgramManager> toEntityList(List<ProgramManagerDTO> dtoList);
}
