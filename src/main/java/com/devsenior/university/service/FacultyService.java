package com.devsenior.university.service;

import java.util.List;

import com.devsenior.university.model.Faculty;

public interface FacultyService {

    Faculty getByCode(Long code);

    List<Faculty> getAll();

    Faculty save(Faculty fac);

    Faculty update(Long code, Faculty faculty);

    void remove(Long code);
}
