package org.example.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    //when spring creates an instance of TopicService, It's going to inject an instance of TopicRepository to it, using Autowired

//    private List<Course> courses = new ArrayList<>(Arrays.asList(
//            new Course("1", "Java", "Programming Language"),
//            new Course("2", "Spring", "Framework"),
//            new Course("3", "Spring Boot", "Bootstrap on top of Spring Framework"),
//            new Course("4", "MongoDb", "NoSQL Database")
//    ));

    public List<Course> getAllCourses(String id){

        //return all the courses related to topic -> id


        List<Course> courses = new ArrayList<>();
        courseRepository.findAll().forEach(
                courses::add  //method reference
        );

        return courses;
    }


    public Course getCourse(String topicId, String courseId){
//        System.out.println("id is: " + id);
//        return topics.stream().filter(t -> t.getId().equals(id)).findFirst().get();

        return courseRepository.findById(courseId).get();
    }

    public void addCourse(Course course){
//        topics.add(topic);

        courseRepository.save(course);
    }

    public void updateCourse(Course course, String id){
//        for(int i=0; i<topics.size(); i++){
//            if(topics.get(i).getId().equals(id)){
//                topics.set(i, topic);
//                return;
//            }
//        }

        courseRepository.save(course);
    }

}
