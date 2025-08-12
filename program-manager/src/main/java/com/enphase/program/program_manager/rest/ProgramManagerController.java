package com.enphase.program.program_manager.rest;

import com.enphase.program.program_manager.dto.ProgramManagerDTO;
import com.enphase.program.program_manager.service.ProgramMangerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/programs")
public class ProgramManagerController {

    @Autowired
    private ProgramMangerService programMangerService;

    @PostMapping
    public ProgramManagerDTO create(@RequestBody ProgramManagerDTO dto) {
        return programMangerService.createProgram(dto);
    }

    @GetMapping("/{id}")
    public ProgramManagerDTO getById(@PathVariable Long id){
       return programMangerService.getProgramById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        programMangerService.deleteProgram(id);

    }
}
