package com.edu.reponsitory;

import com.edu.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class CourseRepository {
    private List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        Course c1 = new Course(); c1.setCode("IELTS-6.5"); c1.setName("IELTS Target 6.5");
        c1.setDescription("Lộ trình IELTS từ 5.0 lên 6.5"); c1.setTeacher("Mr. John");
        c1.setDuration(120); c1.setFee(5000000); c1.setFull(false); c1.setStudentCount(0);
        c1.setStartDate("2026-05-01");
        courses.add(c1);

    }

    public List<Course> findAll() { return courses; }
    public Course findByCode(String code) {
        return courses.stream().filter(c -> c.getCode().equals(code)).findFirst().orElse(null);
    }
    public void delete(String code) {
        courses.removeIf(c -> c.getCode().equals(code));
    }

    public void update(Course course) {
    }
}
