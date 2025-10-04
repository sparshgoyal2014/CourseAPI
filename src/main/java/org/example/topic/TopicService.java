package org.example.topic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class TopicService {

    @Autowired
    private TopicRepository topicRepository;

    //when spring creates an instance of TopicService, It's going to inject an instance of TopicRepository to it, using Autowired

    private List<Topic> topics = new ArrayList<>(Arrays.asList(
            new Topic("1", "Java", "Programming Language"),
            new Topic("2", "Spring", "Framework"),
            new Topic("3", "Spring Boot", "Bootstrap on top of Spring Framework"),
            new Topic("4", "MongoDb", "NoSQL Database")
    ));

    public List<Topic> getAllTopics(){
//        return this.topics;

        List<Topic> topics = new ArrayList<>();
        topicRepository.findAll().forEach(
                topics::add  //method reference
        );

        return topics;
    }


    public Topic getTopic(String id){
//        System.out.println("id is: " + id);
//        return topics.stream().filter(t -> t.getId().equals(id)).findFirst().get();

        return topicRepository.findById(id).get();
    }

    public void addTopic(Topic topic){
//        topics.add(topic);

        topicRepository.save(topic);
    }

    public void updateTopic(Topic topic, String id){
//        for(int i=0; i<topics.size(); i++){
//            if(topics.get(i).getId().equals(id)){
//                topics.set(i, topic);
//                return;
//            }
//        }

        topicRepository.save(topic);
    }

}
