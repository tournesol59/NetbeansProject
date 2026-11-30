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
public class Task {
    private String title;
    
    private String codetype; // preview an enum later
    
    private List<String> reviews; // preview a complex type to store id, lang and version later

    public Task(String title, String codetype) {
        this.title = title;
        this.codetype = codetype;
        this.reviews = new ArrayList<String>();
    }

    public String getTitle() {
        return title;
    }

    public String getCodetype() {
        return codetype;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }

    public void setCodetype(String codetype) {
        this.codetype = codetype;
    }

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
    
}
