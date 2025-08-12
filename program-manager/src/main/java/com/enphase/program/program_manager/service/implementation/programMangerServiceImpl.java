package com.enphase.program.program_manager.service.implementation;

import com.enphase.program.program_manager.domain.ProgramManager;
import com.enphase.program.program_manager.dto.ProgramManagerDTO;
import com.enphase.program.program_manager.mapper.ProgramManagerMapper;
import com.enphase.program.program_manager.repository.ProgramManagerRepo;
import com.enphase.program.program_manager.service.ProgramMangerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class programMangerServiceImpl implements ProgramMangerService {

    @Autowired
    private  ProgramManagerRepo programManagerRepo;

    @Autowired
    private   ProgramManagerMapper programManagerMapper;

    @Override
    public ProgramManagerDTO createProgram(ProgramManagerDTO programDto) {
     ProgramManager programManager = programManagerMapper.toEntity(programDto);
     ProgramManager savedProgramManager = programManagerRepo.save(programManager);
     ProgramManagerDTO programManagerDTO = programManagerMapper.toDto(savedProgramManager);
        return programManagerDTO;
    }

    @Override
    public ProgramManagerDTO getProgramById(Long id) {
        Optional<ProgramManager> programManager = programManagerRepo.findById(id);
        if( programManager.isPresent() ){
             ProgramManagerDTO programManagerDTO = programManagerMapper.toDto(programManager.get());
            return programManagerDTO;
        }
        return null;

    }

    @Override
    public List<ProgramManagerDTO> getAllPrograms() {
        return List.of();
    }

    @Override
    public ProgramManagerDTO updateProgram(Long id, ProgramManagerDTO programDto) {
        return null;
    }

    @Override
    public void deleteProgram(Long id) {

    }
}
