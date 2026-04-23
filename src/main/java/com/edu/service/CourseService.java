package com.edu.service;

import com.edu.model.Course;
import com.edu.reponsitory.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public List<Course> filter(String level, Double maxFee) {
        return repo.findAll().stream()
                .filter(c -> (level == null || c.getName().toLowerCase().contains(level.toLowerCase())))
                .filter(c -> (maxFee == null || c.getFee() <= maxFee))
                .collect(Collectors.toList());
    }

    public Course getDetail(String code) { return repo.findByCode(code); }
    public void updateCourse(Course course) { repo.update(course); }
    public String deleteCourse(String code) {
        Course c = repo.findByCode(code);
        if (c != null) {
            if (c.getStudentCount() == 0) {
                repo.delete(code);
                return "success";
            } else {
                return "error: Không thể hủy khóa học đã có học viên đăng ký";
            }
        }
        return "error: Không tìm thấy khóa học";
    }
}
