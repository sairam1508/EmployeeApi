package com.example.Institute.Controller;


import com.example.Institute.Entity.Student;
import com.example.Institute.Repository.StudentRepository;
import jakarta.websocket.server.ServerEndpoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("stu")
public class StudentController {

    @Autowired
    StudentRepository repo;

    @PostMapping
    public Student post(@RequestBody Student student)
    {
        return repo.save(student);
    }

    @GetMapping
    public List<Student> get()
    {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Student getbyid(@PathVariable Long id)
    {
        return repo.findById(id).orElse(null);
    }


    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student student)
    {
        Student Ex_student=repo.findById(id).orElse(null);
        Ex_student.setId(student.getId());
        Ex_student.setName(student.getName());
        Ex_student.setEmail(student.getEmail());

        return repo.save(Ex_student);

    }

    @PatchMapping("/{id}")
    public Student  updatebypatch(@PathVariable Long id, @RequestBody Student student)
    {
      Student ex_stu=repo.findById(id).orElse(null);


      if(student.getId() != null)
      {
          ex_stu.setId(student.getId());
      }
      if(student.getEmail() != null)

      { ex_stu.setEmail(student.getEmail());
      }
      if(student.getName() != null)
      {  ex_stu.setName(student.getName());}

      return repo.save(ex_stu);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        repo.deleteById(id);
    }

}
