package com.edu.controller;
import com.edu.model.Course;
import com.edu.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping("/list")
    public String listCourses(@RequestParam(value = "level", required = false) String level,
                              @RequestParam(value = "maxFee", required = false) Double maxFee,
                              Model model) {
        List<Course> courses = service.filter(level, maxFee);
        model.addAttribute("courses", courses);
        return "course-list";
    }

    @GetMapping("/detail/{code}")
    public String detail(@PathVariable("code") String code, Model model) {
        Course course = service.getDetail(code);
        model.addAttribute("course", course);
        return "course-detail";
    }

    @GetMapping("/edit/{code}")
    public String editForm(@PathVariable("code") String code, Model model) {
        model.addAttribute("course", service.getDetail(code));
        return "course-edit";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute("course") Course course) {
        service.updateCourse(course);
        return "redirect:/course/list"; // PRG Pattern
    }

    @PostMapping("/delete/{code}")
    public String delete(@PathVariable("code") String code, Model model) {
        String result = service.deleteCourse(code);
        if (result.startsWith("error")) {
            model.addAttribute("courses", service.filter(null, null));
            model.addAttribute("errorMessage", result);
            return "course-list";
        }
        return "redirect:/course/list";
    }
    }

