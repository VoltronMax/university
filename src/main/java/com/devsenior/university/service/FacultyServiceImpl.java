package com.devsenior.university.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.university.model.Faculty;

@Service
public class FacultyServiceImpl implements FacultyService{

    private List<Faculty>faculties = new ArrayList<>();

    @Override
    public Faculty getByCode(Long code) {
        return faculties.stream()
            .filter(f -> f.getCode().equals(code))
            .findFirst()
            .orElse(null);
        }

    @Override
    public List<Faculty> getAll() {
        return faculties;
    }

    @Override
    public Faculty save(Faculty fac) {
        faculties.add(fac);
        return fac;
    }

    @Override
    public Faculty update(Long code, Faculty faculty) {
        var exs = getByCode(code);
        if(exs==null){
            return null;
        }
        exs.setAdress(faculty.getAdress());
        exs.setName(faculty.getName());
        return exs;

    }

    @Override
    public void remove(Long code) {
        faculties = faculties.stream()
        .filter(f->!f.getCode().equals(code))
        .toList();
    }
}
