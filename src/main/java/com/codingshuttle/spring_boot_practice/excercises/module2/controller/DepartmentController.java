package com.codingshuttle.spring_boot_practice.excercises.module2.controller;

import com.codingshuttle.spring_boot_practice.excercises.module2.dto.DepartmentDTO;
import com.codingshuttle.spring_boot_practice.excercises.module2.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping(path = "/{id}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long id){
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDepartment(){
        return ResponseEntity.ok(departmentService.getAllDepartment());
    }

    @PostMapping
    public ResponseEntity<DepartmentDTO> createDepartment(@RequestBody @Valid DepartmentDTO departmentDTO){
        return new ResponseEntity<>(departmentService.createDepartment(departmentDTO), HttpStatus.CREATED);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<DepartmentDTO> updateDepartment(Map<String, Object> updates, Long id){
        return ResponseEntity.ok(departmentService.updateDepartment(id, updates));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Boolean> deleteDepartmentById(@PathVariable Long id){
        return ResponseEntity.ok(departmentService.deleteDepartmentById(id));
    }
}
