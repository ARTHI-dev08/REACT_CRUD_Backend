package com.studentdb.reactbackend.Repository;

import com.studentdb.reactbackend.Entity.studentinfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StuREpo extends JpaRepository<studentinfo,Integer> {

}
