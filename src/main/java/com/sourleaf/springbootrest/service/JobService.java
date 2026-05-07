package com.sourleaf.springbootrest.service;

import com.sourleaf.springbootrest.model.JobPost;
import com.sourleaf.springbootrest.repo.JobRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {

//    @Autowired
    private final JobRepo repo;

    //Constructor Injection
    public JobService(JobRepo repo)
    {this.repo = repo; }


    public void load() {
        List<JobPost> jobs =  new ArrayList<>(Arrays.asList(

        new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),

        new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
                List.of("HTML", "CSS", "JavaScript", "React")),

        new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                List.of("Python", "Machine Learning", "Data Analysis")),

        new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5,
                List.of("Networking", "Cisco", "Routing", "Switching")),

        new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
                List.of("iOS Development", "Android Development", "Mobile App")),
        new JobPost(6, "Data Analyst","Must have good experience in excel,python and powerBI",2,
                List.of("Python","Excel","PowerBI"))
));

        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }

    public List<JobPost> getAllJobs() {
        return repo.findAll();
    }

    public JobPost getJob(int postId) {
        return repo.findById(postId).orElse(new JobPost());
    }

    public void addJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void deleteJob(int postId) {
            repo.deleteById(postId);
    }

    public boolean checkId(int postId)
    {
        return repo.existsById(postId);
    }
}

//public void addJob(JobPost jobPost)
//{
//    repo.addJob(jobPost);
//}
//
//public List<JobPost> getAllJobs()
//{
//    return repo.getAllJobs();
//}
//
//public JobPost getJob(int postId) {
//    return repo.getJob(postId);
//}
//
//public void updateJob(JobPost jobPost) {
//    repo.updateJob(jobPost);
//}
//
//public void deleteJob(int postId) {
//    repo.deleteJob(postId);