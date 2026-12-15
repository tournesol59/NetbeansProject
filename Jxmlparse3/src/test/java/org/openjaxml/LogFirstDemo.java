/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.openjaxml;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 *
 * @author frede
 */
public class LogFirstDemo {

    //private static final System.Logger logger = System.getLogger(LogFirstDemo.class.getName());
    private static final Logger logger = LogManager.getLogger(LogFirstDemo.class);
    
    @Test
    public void givenLoggerWithDefaultConfig_whenLogToConsole_thanOK()
      throws Exception {
        
        Exception e = new RuntimeException("This is only a test!");

        logger.info("This is a simple message at INFO level. " +
          "It will be hidden.");
        logger.error("This is a simple message at ERROR level. " +
        "This is the minimum visible level.", e);
    }
}