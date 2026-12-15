/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.dao;

import org.openjaxml.ValidationReport;
import org.openjaxml.Task;
import org.openjaxml.User;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author frede
 */
public class ValidationReportDAO  implements IEntityDAO<ValidationReport> {
    
    @Override
    public List<ValidationReport> findAll() {
        List<ValidationReport> listValidationReport = new ArrayList<>();
        List<User> listReviewer = new ArrayList<>();
        User user1 = new User("Fabrice", "Lajous", "Test Navigability engineer");
        User user2 = new User("Benoit", "Michel", "Safety Engineer");
        listReviewer.add(user1);
        listReviewer.add(user2);
        
        ValidationReport rep1 = new ValidationReport(1, 1, "Revue of the Air Conditioning pack temperature regulation", listReviewer);
        ValidationReport rep2 = new ValidationReport(2, 2, "Revue of the FMEA analysis to Air Conditioning pack", listReviewer);
        listValidationReport.add(rep1);
        listValidationReport.add(rep2);
        
        return listValidationReport;
    }
    
    @Override
    public ValidationReport save(ValidationReport report) {
        //...
        return report;
    }
    
    @Override
    public void update(ValidationReport report) {
        //...
      
    }
    
}
