/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml;

import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author frede
 */
public class ValidationReport {
    private long id;
    
    private int task_id;
    
    private String content;
    
    private List<User> reviewers;

    public ValidationReport(long id, int task_id, String content, List<User> reviewers) {
        this.id = id;
        this.task_id = task_id;
        this.content = content;
        this.reviewers = reviewers;
    }

    public long getId() {
        return id;
    }

    public int getTaskId() {
        return task_id;
    }

    public String getContent() {
        return content;
    }

    public List<User> getReviewers() {
        return reviewers;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setTaskId(int task_id) {
        this.task_id = task_id;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setReviewers(List<User> reviewers) {
        this.reviewers = reviewers;
    }

    @Override
    public String toString() {
        return "ValidationReport{" + "id=" + id + ", task_id=" + task_id + ", content=" + content + ", reviewers=" + reviewers.size() + '}';
    }
    
}
