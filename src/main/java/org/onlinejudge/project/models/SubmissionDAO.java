package org.onlinejudge.project.models;

import lombok.Data;

@Data
public class SubmissionDAO {
  
  private String problemId;
  private String code;
  private String submissionId;
  private String language;
  private String userId;

}
