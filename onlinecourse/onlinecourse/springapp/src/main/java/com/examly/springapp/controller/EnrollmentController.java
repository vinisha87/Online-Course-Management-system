package com.examly.springapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    @GetMapping("/{enrollmentId}")
    public ResponseEntity<?> getEnrollmentById(
            @PathVariable Long enrollmentId) {

        return ResponseEntity.ok().build();
    }
}
/*package com.examly.springapp.controller;

public class EnrollmentController {

    
}*/

