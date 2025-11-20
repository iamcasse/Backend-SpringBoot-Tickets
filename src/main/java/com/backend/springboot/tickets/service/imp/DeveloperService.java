package com.backend.springboot.tickets.service.imp;

import com.backend.springboot.tickets.dto.input.DeveloperDtoInput;
import com.backend.springboot.tickets.dto.output.DeveloperDtoOut;
import com.backend.springboot.tickets.entity.Developer;
import com.backend.springboot.tickets.entity.Rol;
import com.backend.springboot.tickets.exception.DuplicateEmailDeveloperException;
import com.backend.springboot.tickets.repository.DeveloperRepository;
import com.backend.springboot.tickets.repository.RoleRepository;
import com.backend.springboot.tickets.service.IDeveloperService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeveloperService implements IDeveloperService {

    private final Logger LOGGER = LoggerFactory.getLogger(DeveloperService.class);
    private final DeveloperRepository developerRepository;
    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;

    public DeveloperService(DeveloperRepository developerRepository, RoleRepository roleRepository, ModelMapper modelMapper) {
        this.developerRepository = developerRepository;
        this.roleRepository = roleRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    @Transactional(readOnly = true)
    public List<Developer> listDevelopers() {
        return developerRepository.findAll();
    }


    @Override
    @Transactional
    public DeveloperDtoOut createDeveloper(DeveloperDtoInput developerDtoInput) {


        Developer developer = developerRepository.findByEmail(developerDtoInput.getEmail())
                        .orElseThrow(() -> new DuplicateEmailDeveloperException("Ya existe el developer"));

/*        developerRepository.findByEmail(developerDtoInput.getEmail())
                .ifPresent(d -> {
                    throw new DuplicateEmailDeveloperException("Ya existe el developer");
                });

        developerRepository.findByEmail(developerDtoInput.getEmail()).map(d -> {
            throw new DuplicateEmailDeveloperException("Ya existe el developer");
        });*/


        Developer developerEntity = modelMapper.map(developerDtoInput, Developer.class);
        LOGGER.info("Developer entity --> {}", developerEntity);

        developerEntity.setRoles(getRoles(developerEntity));
        Developer newDeveloper = developerRepository.save(developerEntity);
        DeveloperDtoOut developerDtoOut = modelMapper.map(newDeveloper, DeveloperDtoOut.class);
        LOGGER.info("Developer DTO out --> {}", developerDtoOut);

        return developerDtoOut;
    }

    @Override
    @Transactional(readOnly = true)
    public Developer getDeveloperById(Long id) {
        return developerRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Developer updateDeveloper(Developer developer, Long id) {

        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper != null) {
            existingDeveloper.setId(id);
            existingDeveloper.setName(developer.getName());
            existingDeveloper.setUsername(developer.getUsername());
            existingDeveloper.setPassword(developer.getPassword());
            existingDeveloper.setEmail(developer.getEmail());
            existingDeveloper.setRoles(getRoles(developer));
            existingDeveloper.setEnabled(developer.getEnabled());

            // Update other fields as necessary
            return developerRepository.save(existingDeveloper);
        }


        return null;
    }

    private List<Rol> getRoles(Developer developer) {

        List<Rol> roles = new ArrayList<>();

        roleRepository.findByName("ROLE_USER").ifPresent(roles::add);

        if (developer.getAdmin()) roleRepository.findByName("ROLE_ADMIN").ifPresent(roles::add);


        return roles;

    }

    @Override
    @Transactional
    public void deleteDeveloper(Long id) {
        developerRepository.deleteById(id);

    }
}
