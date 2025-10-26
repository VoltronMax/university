package com.devsenior.university.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.university.model.CreateProgramRequest;
import com.devsenior.university.model.Program;
import com.devsenior.university.service.ProgramService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("api/programs")
public class ProgramController {

    private final ProgramService service;

    public ProgramController(ProgramService service) {
        this.service = service;
    }

    @GetMapping("/faculty/{code}")
    public List<Program> getAllByFaculty(@PathVariable Long code){
        return service.getAllByFaculty(code);
    }

    @GetMapping("/{code}")
    public Program getByCode(@PathVariable Long code){
        return service.getByCode(code);
    }

    @PostMapping
    public Program create(@RequestBody CreateProgramRequest p) {
        return service.create(p);
    }

    @PutMapping("/{code}")
    public Program update(@PathVariable Long code, @RequestBody Program program) {
        return service.update(code, program);
    }

    @PatchMapping("/{code}/{action}")
    public Program modifyActive(@PathVariable Long code, @PathVariable String action){
        return service.modifyActive(code, action);
    }
    
    }
    


    
    

