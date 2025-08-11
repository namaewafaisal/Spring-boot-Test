package com.demospring.myspringboottest.enrollment;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.demospring.myspringboottest.course.Course;

public interface EnrollmentRepo extends MongoRepository<Enrollment, ObjectId>{
   

    List<Enrollment> findByUsername(String username);
    Optional<Enrollment> findByUsernameAndCourseId(String username , ObjectId courseId);
    Optional<Course> deleteByUsernameAndCourseId(String username, ObjectId objectId);
    List<Enrollment> findByUsernameAndIsCompleted(String username, boolean b);
}
