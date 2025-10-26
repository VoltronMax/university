package com.devsenior.university.service;

import java.util.List;

import com.devsenior.university.model.*;

public interface ProgramService {

    List<Program> getAllByFaculty(Long code);

    Program getByCode(Long code);

    Program create(CreateProgramRequest p);

    Program update(Long code, Program program);

    Program modifyActive(Long code, String action);

    
    
}
