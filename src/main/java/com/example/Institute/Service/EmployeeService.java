package com.example.Institute.Service;

import com.example.Institute.Entity.Employee;
import com.example.Institute.Entity.Student;
import com.example.Institute.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    public EmployeeRepository repo;

    public Employee post(Employee employee)
    {
        return repo.save(employee);
    }

    public Employee getbyid(Long id)
    {
        return repo.findById(id).orElse(null);
    }

    public List<Employee> getAll()
    {
        return repo.findAll();

    }

    public Employee  update(Long id, Employee employee)
    {
        Employee emp=repo.findById(id).orElse(null);
        emp.setId(employee.getId());
         emp.setName(employee.getName());
         emp.setDepartment(emp.getDepartment());
         return repo.save(emp);

    }

    public void delete(Long id)
    {
        repo.deleteById(id);
    }

}
