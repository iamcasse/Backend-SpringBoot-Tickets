package com.backend.springboot.tickets.controller;

import com.backend.springboot.tickets.dto.input.DeveloperDtoInput;
import com.backend.springboot.tickets.dto.output.DeveloperDtoOut;
import com.backend.springboot.tickets.entity.Developer;
import com.backend.springboot.tickets.service.IDeveloperService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final IDeveloperService developerService;

    public DeveloperController(IDeveloperService developerService) {
        this.developerService = developerService;
    }


    @GetMapping
    public List<Developer> listDevelopers() {
        return developerService.listDevelopers();
    }

    @PostMapping
    public DeveloperDtoOut createDeveloper(@RequestBody @Valid DeveloperDtoInput developer) {
        return developerService.createDeveloper(developer);

    }

    @GetMapping("/{id}")
    public Developer getDeveloperById(@PathVariable Long id) {
        return developerService.getDeveloperById(id);
    }

    @PutMapping("/{id}")
    public Developer updateDeveloper(@RequestBody Developer developer, @PathVariable Long id) {
        return developerService.updateDeveloper(developer, id);
    }

    @DeleteMapping("/{id}")
    public void deleteDeveloper(Long id) {
        developerService.deleteDeveloper(id);
    }




}
