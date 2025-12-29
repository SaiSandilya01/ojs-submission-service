package org.onlinejudge.project.controllers;

import org.onlinejudge.project.models.SubmissionDAO;
import org.onlinejudge.project.services.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class SubmissionController {

   private final SubmissionService submissionService;

   public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

  @PostMapping("/v1/api/problems/{problemId}/submit")
  public ResponseEntity<String> postMethodName(@RequestBody SubmissionDAO entity, @PathVariable String problemId) {

      //TODO: process POST request
      System.out.println(entity.getProblemId() + entity.getCode());
     

      submissionService.publish(entity);
      
      return ResponseEntity.ok("Submission sent to queue");
  }
  
  
}
