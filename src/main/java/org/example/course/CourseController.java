package org.example.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {

    @Autowired  //Dependency Injection
    private CourseService courseService;


    @RequestMapping(value = "/topics/{id}/courses", method = RequestMethod.GET)
    public List<Course> getAllCourses(@PathVariable String id){
        return courseService.getAllCourses(id);
    }

    // With the help of annotation, our returned object is converted to JSON,
    // by the spring boot framework (because we have provided the RestController and RequestMapping annotation)

    @RequestMapping("/topics/{topicId}/courses/{courseId}")
    public Course getCourse(@PathVariable String topicId, @PathVariable String courseId){
        return courseService.getCourse(topicId, courseId);
    }

    @RequestMapping(value = "/topics", method = RequestMethod.POST)
    public void addCourse(@RequestBody Course course){
        courseService.addCourse(course);
    }

    @RequestMapping(value = "/topics/{id}", method = RequestMethod.PUT)
    public void updateCourse(@RequestBody Course course, @PathVariable String id){
        courseService.updateCourse(course, id);
    }

}
