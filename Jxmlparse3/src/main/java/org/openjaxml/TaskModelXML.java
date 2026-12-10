package org.openjaxml;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.List;
import java.util.ArrayList;
import org.openjaxml.*;

import java.io.File;
import org.w3c.dom.Document;
// les ressources suivantes sont automatiquement intégrées dans le jdk
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import java.io.IOException;
import org.xml.sax.SAXException;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.NamedNodeMap;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
/**
 *
 * @author frede
 */
public class TaskModelXML {
    
    public List<Task> getAllReviewsByTaskTitle(String searchTitle) {
        
        List<Task> listReviewsOfTask = new ArrayList<>();
        
        final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        try {
            final DocumentBuilder builder = factory.newDocumentBuilder();
            /*
            Step 2: load file with URL
            */
            final String xmlFile = "actionrevues.xml";
            ///the following two lines are commented because they generate an error: An exception occurred ..
            ///  because "resource" is null"
            //ClassLoader classLoader = this.getClass().getClassLoader();
            //URL resource = classLoader.getResource(xmlFile);
            URL resource = this.getClass().getResource(xmlFile);
            Document document = builder.parse(new File(resource.toURI()));
            /*
            * Step 3 affichage des elements du prologue
            */
            //Affiche la version de XML
            System.out.println(document.getXmlVersion());

            //Affiche l'encodage
            System.out.println(document.getXmlEncoding());  

            //Affiche s'il s'agit d'un document standalone      
            System.out.println(document.getXmlStandalone());
            /*
            * Step 4 affichge de l element racine
            mais on bascule ensuite vers l utilisation de getElementsByTagName
            */
            final Element racine = document.getDocumentElement();
            System.out.println(racine.getNodeName());
            final NodeList nodeList = document.getElementsByTagName("taskreview");
            Node first = nodeList.item(0);
            int nt = nodeList.getLength();
            System.out.println("node list length: "+nodeList.getLength());
            
            /*
            * Step 5: parcours de la liste
            */
            Element taskit;
            int ntr;
            String tasktitre="";
            String tasktype="";
            for (int j=0; j < nt; j++) {
                taskit = (Element) document.getElementsByTagName("taskreview").item(j); 
                if (taskit.getNodeType() == Node.ELEMENT_NODE) {
                    NodeList nodeSecondList = taskit.getChildNodes();
                    ntr = nodeSecondList.getLength();
                    System.out.println("nodes task item list length: "+ntr);
                    
                    /*for (int i=0; i < ntr; i++) {
                     Element taskrev = (Element) nodeSecondList.item(i);
                    */
                    tasktitre = taskit.getElementsByTagName("tasktitle").item(0).getTextContent();
                    tasktype = taskit.getElementsByTagName("tasktype").item(0).getTextContent();

                    //}
                    if (tasktitre == searchTitle) {
                        Task addTask = new Task(tasktitre, tasktype);
                        listReviewsOfTask.add(addTask);
                    }
                }
            }
            
        } catch (final ParserConfigurationException e) {
            e.printStackTrace();
        }  catch (final SAXException e) {
            e.printStackTrace();
	} catch (final IOException e) {
            e.printStackTrace();
        } catch (final URISyntaxException e) {
            e.printStackTrace();
	} catch (IllegalArgumentException e) {
            e.printStackTrace();
        } 
        
        return listReviewsOfTask;
    }
}
