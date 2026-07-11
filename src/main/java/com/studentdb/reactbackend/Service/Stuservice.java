package com.studentdb.reactbackend.Service;

import com.studentdb.reactbackend.Entity.studentinfo;
import com.studentdb.reactbackend.Repository.StuREpo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Stuservice {
    @Autowired
    StuREpo repo;
    public List<studentinfo> getAllStudent(){
        return repo.findAll();
    }
    public studentinfo saveStudent(studentinfo student){
        return repo.save(student);
    }
    public studentinfo updateStudent(studentinfo student){
        return repo.save(student);
    }
    public void deleteStudent(int ID){
        repo.deleteById(ID);
    }

}
