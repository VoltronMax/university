package com.devsenior.university.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.university.model.CreateProgramRequest;
import com.devsenior.university.model.Program;

@Service
public class ProgramServiceimpl implements ProgramService {

    private final List<Program>programs;
    
    private final FacultyService facultyService;

    
    public ProgramServiceimpl(FacultyService facultyService) {
        this.facultyService = facultyService;
        this.programs = new ArrayList<>();
    }

    @Override
    public List<Program> getAllByFaculty(Long code) {
        return programs.stream()
        .filter(p -> p.getFaculty().getCode().equals(code))
        .toList();
    }

    @Override
    public Program getByCode(Long code) {
        return programs.stream()
        .filter(p -> p.getCode().equals(code))
        .findFirst()
        .orElse(null);
    }

    @Override
    public Program create(CreateProgramRequest p) {
        var fac = facultyService.getByCode(p.getFacultyCode());
        var program = new Program(p.getCode(), p.getName(), fac, p.getType(), p.getActive());

        programs.add(program);
        return program;
    }

    @Override
    public Program update(Long code, Program program) {
        var existing = getByCode(code);

        if(existing==null){
            return null;
        }

        existing.setName(program.getName());
        existing.setType(program.getType());
        existing.setFaculty(program.getFaculty());
        existing.setActive(program.getActive());

        return existing;

    }

    @Override
    public Program modifyActive(Long code, String action) {
        var exs = getByCode(code);
        if(exs==null){
            return null;
        }

        switch (action) {
            case "activate":
            exs.setActive(true);
                break;

            default:
            exs.setActive(false);
                break;
        }
        return exs;
    }
    
}
