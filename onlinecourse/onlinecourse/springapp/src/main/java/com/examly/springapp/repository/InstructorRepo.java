package com.examly.springapp.repository; // make sure your package is correct

import com.examly.springapp.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InstructorRepo extends JpaRepository<Instructor, Long> {
    
    List<Instructor> findBySpecializationIgnoreCase(String specialization);

}
