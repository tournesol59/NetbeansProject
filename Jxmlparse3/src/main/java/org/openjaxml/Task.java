/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml;

import java.util.Date;
import java.text.DateFormat;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author frede
 */
public class Task {
    
    private long id;
    
    private long user_id;
    
    private String title;
    
    private String codetype; // preview an enum later
    
    private Date dueDate;
    
    private boolean complete;
    
   // private List<String> reviews; // preview a complex type to store id, lang and version later

    public Task(String title, String codetype) {
        this.title = title;
        this.codetype = codetype;
        //this.reviews = new ArrayList<String>();
    }
    
    public Task(int id, int user_id, String title, String codetype) {
        this.id = (long) id;
        this.user_id = (long) user_id;
        this.title = title;
        this.codetype = codetype;
        //this.reviews = new ArrayList<String>();
    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = (long) id;
    }

    public long getUserId() {
        return user_id;
    }

    public void setUserId(long user_id) {
        this.user_id = user_id;
    }
    
    public String getTitle() {
        return title;
    }

    public String getCodeType() {
        return codetype;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }

    public void setCodeType(String codetype) {
        this.codetype = codetype;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public String getDueDateString() {
        String DATE_FORMAT = "MMM d, yyyy HH:mm a";
        DateFormat formatter = new SimpleDateFormat(DATE_FORMAT);
        return formatter.format(this.dueDate);  
    }

    public boolean isComplete() {
        return complete;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    
    public void setDueDateString(String dueDateStr) {
        String DATE_FORMAT = "MMM d, yyyy HH:mm a";
        try {
            SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT, Locale.ENGLISH);
        
            //formatter.setTimeZone(TimeZone("America/New York"));
            Date date = formatter.parse(dueDateStr);
            this.dueDate = date;
        } catch (Exception e) {
            System.out.println("Task dueDate conversion from String failed");
        }
    }
    
    public void setComplete(boolean complete) {
        this.complete = complete;
    }
/*
    public void setReviews(List<String> reviews) {
        this.reviews = reviews;
    }

    public String getPreciseReview(int id) {
        return reviews.get(id);
    }
    
    public void setPreciseReviews(int id, String review) {
        if (this.reviews.contains(review)) {
              String updreview=reviews.get(id);
              updreview=review;
              reviews.remove(id);
              reviews.add(updreview);
          } else {
            this.reviews.add(review);
        }  
    }
    */
}
