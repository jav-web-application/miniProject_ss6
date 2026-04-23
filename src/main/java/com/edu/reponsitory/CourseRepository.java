package com.edu.reponsitory;

import com.edu.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class CourseRepository {
    private List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        // Khóa học 1 (Có sẵn)
        Course c1 = new Course();
        c1.setCode("IELTS-6.5");
        c1.setName("IELTS Target 6.5");
        c1.setDescription("Lộ trình IELTS từ 5.0 lên 6.5");
        c1.setTeacher("Mr. John");
        c1.setDuration(120);
        c1.setFee(5000000);
        c1.setFull(false);
        c1.setStudentCount(0);
        c1.setStartDate("2026-05-01");
        courses.add(c1);

        // Khóa học 2
        Course c2 = new Course();
        c2.setCode("IELTS-7.5");
        c2.setName("IELTS Intensive 7.5");
        c2.setDescription("Khóa học cấp tốc đạt mục tiêu 7.5+");
        c2.setTeacher("Ms. Sarah");
        c2.setDuration(150);
        c2.setFee(8500000);
        c2.setFull(false);
        c2.setStudentCount(5);
        c2.setStartDate("2026-06-15");
        courses.add(c2);

        // Khóa học 3
        Course c3 = new Course();
        c3.setCode("TOEIC-650");
        c3.setName("TOEIC Breakthrough 650");
        c3.setDescription("Luyện đề và mẹo thi TOEIC format mới");
        c3.setTeacher("Mr. Alex");
        c3.setDuration(80);
        c3.setFee(3200000);
        c3.setFull(true);
        c3.setStudentCount(30);
        c3.setStartDate("2026-05-20");
        courses.add(c3);

        // Khóa học 4
        Course c4 = new Course();
        c4.setCode("COMM-PRO");
        c4.setName("English Communication Pro");
        c4.setDescription("Giao tiếp tự tin với người bản xứ trong 3 tháng");
        c4.setTeacher("Mr. David");
        c4.setDuration(60);
        c4.setFee(4500000);
        c4.setFull(false);
        c4.setStudentCount(0);
        c4.setStartDate("2026-07-01");
        courses.add(c4);

        // Khóa học 5
        Course c5 = new Course();
        c5.setCode("KIDS-FUN");
        c5.setName("English for Kids");
        c5.setDescription("Khơi gợi đam mê tiếng Anh cho trẻ qua trò chơi");
        c5.setTeacher("Ms. Emily");
        c5.setDuration(100);
        c5.setFee(6000000);
        c5.setFull(false);
        c5.setStudentCount(12);
        c5.setStartDate("2026-06-01");
        courses.add(c5);
    }

    public List<Course> findAll() { return courses; }
    public Course findByCode(String code) {
        return courses.stream().filter(c -> c.getCode().equals(code)).findFirst().orElse(null);
    }
    public void delete(String code) {
        courses.removeIf(c -> c.getCode().equals(code));
    }

    public void update(Course updatedCourse) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCode().equals(updatedCourse.getCode())) {
                courses.set(i, updatedCourse);
                return;
            }
        }
    }
}
