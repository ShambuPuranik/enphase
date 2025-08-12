package com.enphase.program.program_manager.domain;
import javax.persistence.*;


import lombok.*;

import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "program_manager")
public class ProgramManager {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "program_id")
    private Long id;

    @Column(name = "program_name")
    private String name;

    @Column(name = "program_description")
    private String description;
}
