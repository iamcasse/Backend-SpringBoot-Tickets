package com.backend.springboot.tickets.service;

import com.backend.springboot.tickets.dto.input.DeveloperDtoInput;
import com.backend.springboot.tickets.dto.output.DeveloperDtoOut;
import com.backend.springboot.tickets.entity.Developer;

import java.util.List;

public interface IDeveloperService {

    List<Developer> listDevelopers();
    DeveloperDtoOut createDeveloper(DeveloperDtoInput developer);
    Developer getDeveloperById(Long id);
    Developer updateDeveloper(Developer developer, Long id);
    void deleteDeveloper(Long id);


}
