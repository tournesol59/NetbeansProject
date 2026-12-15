/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml.config;

/**
 *
 * @author frede
 */

import org.openjaxml.TaskDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


    @Configuration
    @ComponentScan(basePackages = "org.openjaxml")
    public class ProjectConfig {

        @Bean
        public TaskDataSource taskDataSource() {
            TaskDataSource tds = new TaskDataSource("jdbc:h2:~/mytaskdb", "SA", "");
            return tds;
        }

}

