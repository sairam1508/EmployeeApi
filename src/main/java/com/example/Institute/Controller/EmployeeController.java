package com.example.Institute.Controller;

import com.example.Institute.Dto.ApiResponse;
import com.example.Institute.Entity.Employee;
import com.example.Institute.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    EmployeeService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> create(@RequestBody Employee employee)
    {
        Employee employee1=service.post(employee);
        ApiResponse<Employee> response=ApiResponse.success(
                HttpStatus.CREATED.value(),
                "Employee Created Successfully",
                employee1
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAll()
    {
       List<Employee> emp= service.getAll();
        ApiResponse<List<Employee>> response=ApiResponse.success(
                HttpStatus.OK.value(),
        "Employee created successfully",
        emp
        );

        return ResponseEntity.ok(response);
    }



    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>>  getbyid(@PathVariable Long id)
    {
        Employee emp= service.getbyid(id);
        ApiResponse<Employee> response = ApiResponse.success(
                HttpStatus.OK.value(),
                "Employee fetched Successfully",
                emp
        );
         return ResponseEntity.ok().body(response);

    }




    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> update(@PathVariable Long id, @RequestBody Employee employee)
    {
        Employee emp=service.update(id,employee);
        ApiResponse<Employee> response=ApiResponse.success(
                HttpStatus.OK.value(),
                "Employee Details Updated succesfully",
                emp
        );
        return ResponseEntity.ok(response);
    }
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id)
//    {
//        service.delete(id);
//        ResponseEntity.noContent().build();
//    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id)
    {
        service.delete(id);
        ApiResponse<Void> response =ApiResponse.success(
                HttpStatus.NO_CONTENT.value(),
            "Employee Removed Successfully",
            null
    );
        return ResponseEntity.ok(response);
    }
}

