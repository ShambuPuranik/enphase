package com.enphase.program.program_manager.service;

import com.enphase.program.program_manager.dto.ProgramManagerDTO;

import java.util.List;

public interface ProgramMangerService {
    ProgramManagerDTO createProgram(ProgramManagerDTO programDto);
    ProgramManagerDTO getProgramById(Long id);
    List<ProgramManagerDTO> getAllPrograms();
    ProgramManagerDTO updateProgram(Long id, ProgramManagerDTO programDto);
    void deleteProgram(Long id);
}
