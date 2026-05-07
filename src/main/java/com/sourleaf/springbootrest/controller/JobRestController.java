package com.sourleaf.springbootrest.controller;


import com.sourleaf.springbootrest.model.JobPost;
import com.sourleaf.springbootrest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class JobRestController {

    @Autowired
    private JobService service;


    @GetMapping("jobPosts")
    public ResponseEntity<List<JobPost>> getAllJobs(){
        List<JobPost> jobPosts = service.getAllJobs();
        return new ResponseEntity<>(jobPosts,HttpStatus.OK);
    }

    @GetMapping("jobPost/{postId}")
    public ResponseEntity<JobPost> getJob(@PathVariable("postId") int postId)
    {
        JobPost post = service.getJob(postId);
        return new ResponseEntity<>(post,HttpStatus.FOUND);
    }

    @GetMapping("jobPosts/keyword/{keyword}")
    public ResponseEntity<List<JobPost>> searchByKeyword(@PathVariable("keyword") String keyword)
    {
        List<JobPost> jobPosts = service.search(keyword);
        if(!jobPosts.isEmpty())
            return new ResponseEntity<>(jobPosts,HttpStatus.FOUND);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping("jobPost")
    public ResponseEntity<JobPost> addJob(@RequestBody JobPost jobPost)
    {
        service.addJob(jobPost);
        JobPost post = service.getJob(jobPost.getPostId());
        return new ResponseEntity<>(post, HttpStatus.CREATED);
    }

    @PutMapping("jobPost")
    public ResponseEntity<JobPost> updateJob(@RequestBody JobPost jobPost)
    {
        service.updateJob(jobPost);
        JobPost post = service.getJob(jobPost.getPostId());
        return new ResponseEntity<>(post, HttpStatus.OK);
    }

    @DeleteMapping("jobPost/{postId}")
    public ResponseEntity<String> deleteJob(@PathVariable("postId") int postId){
        if(service.checkId(postId))
            return new ResponseEntity<>("Deleted",HttpStatus.GONE);
         else
            return new ResponseEntity<>("Record not found for id : "+postId,HttpStatus.NOT_FOUND);
    }








    @GetMapping("load")
    public String loadData()
    {
        service.load();
        return "success";
    }
}
