/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml;

/**
 *
 * @author frede
 */
import org.springframework.context.annotation.Configuration;

@Configuration
public class TaskDataSource {
    
    private String databUrl;
    
    private String userName;
    
    private String password;

    public TaskDataSource(String databUrl, String userName, String password) {
        this.databUrl = databUrl;
        this.userName = userName;
        this.password = password;
    }

    public String getDatabUrl() {
        return databUrl;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public void setDatabUrl(String databUrl) {
        this.databUrl = databUrl;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
}
