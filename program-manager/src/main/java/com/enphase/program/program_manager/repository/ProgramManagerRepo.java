package com.enphase.program.program_manager.repository;

import com.enphase.program.program_manager.domain.ProgramManager;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgramManagerRepo extends JpaRepository<ProgramManager, Long> {
}
