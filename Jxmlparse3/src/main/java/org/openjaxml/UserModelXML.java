package org.openjaxml;

import java.util.List;
import java.util.ArrayList;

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

public class UserModelXML {

    public static UserModelXML INSTANCE;
    
    private UserModelXML() {}
    
    public static UserModelXML getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new UserModelXML();
        }
        return INSTANCE;
    }
    
    public List<String> findAllUsers() {
		List<String> listUsers = new ArrayList<>();
		// simple test
		//listUsers.add("Prevost");
	
		/*
		* Step 1: creation d'une fabrique qui donne l'instance d'un builder pour le document
		*/
		final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		try {
			final DocumentBuilder builder = factory.newDocumentBuilder();
		
		/*
		* Step 2: creation du parser qui renvoie un objet Document
		*/
		//	final String directory = "D:\\Frederic\\eclipse-workspace\\xmlparse\\src\\main\\resources\\org\\jaxml\\parse";
		//	final String xmlFile = directory + "\\" + "repertoire.xml";
			final String xmlFile = "repertoire.xml";
			//ClassLoader classLoader = this.getClass().getClassLoader();
			//URL resource = classLoader.getResource(xmlFile);
			URL resource = this.getClass().getResource(xmlFile); // fred: important, this is a fix
                        System.out.println(resource.toURI().toString());
		//	if (resource == null) {
		//		throw new IllegalArgumentException("file not found! "+ xmlFile);
		//	} else {
		//		Document document = builder.parse(new File(resource.toURI()));
		//	}
                        Document document = builder.parse(new File(resource.toURI()));
                      //  Document document = builder.parse(new File("C:\\Users\\frede\\OneDrive\\Documents\\NetBeansProjects\\Jxmlparse3\\src\\main\\resources\\org\\openjaxml\\repertoire.xml"));
                        document.getDocumentElement().normalize();
		/*
		* step 3: afficher la version, l'encodage et s'il s'agit d'un document standalone
		*/
			System.out.println(document.getXmlVersion());
			System.out.println(document.getXmlEncoding());
			System.out.println(document.getXmlStandalone());
			
		/*
		* step 4: recuperation de l element racine, mais a partir d ici on prefere prendre getElementByTagName
		*/
                        final Element racine = document.getDocumentElement();
                        System.out.println("racine: "+racine.getNodeName());
			NodeList nodeList = document.getElementsByTagName("utilisateur");
			Node first = nodeList.item(0);
                        int nu = nodeList.getLength();  // nombre d utilisateurs
			System.out.println("node list length: "+nodeList.getLength());

                        first = document.getElementsByTagName("utilisateur").item(0);
			NamedNodeMap attrList = first.getAttributes();
 		/*
		* step 5: parcours de la liste
		*/             
                    Element personne;
			//Node first = document.getElementsByTagName("utilisteur").item(0);
                    for (int j=0; j < nu; j++) {
                        personne = (Element) document.getElementsByTagName("utilisateur").item(j); 
                        if (personne.getNodeType() == Node.ELEMENT_NODE) {
                            nodeList = personne.getChildNodes();
                            int n = nodeList.getLength();
                            System.out.println("node items list length: "+n);
                           // Node current;
                            final Element nom = (Element) personne.getElementsByTagName("nom").item(0);
                            final Element prenom = (Element) personne.getElementsByTagName("prenom").item(0);
                            final Element fonction = (Element) personne.getElementsByTagName("fonction").item(0);
                            User currentUser = new User(nom.getTextContent(), prenom.getTextContent(), fonction.getTextContent());
                            System.out.println("utilisateur j="+j+", (sexe:"+personne.getAttribute("sexe")+"), nom:"+nom.getTextContent()
                                    +", prenom:"+prenom.getTextContent()
                                    +", fonction:"+fonction.getTextContent());
                            listUsers.add(nom.getTextContent());
                        }
                    }
                
		} catch (final ParserConfigurationException e) {
                    e.printStackTrace();
		} catch (final SAXException e) {
                    e.printStackTrace();
		} catch (final IOException e) {
                    e.printStackTrace();
		} catch (final URISyntaxException e) {
                    e.printStackTrace();
		} catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
		return listUsers;
	}

    // now a temporary implementation of the function that search for a particular user, based on the
    // string property of its name. This shall be used in the RadioButton event selected method
    public User findUserByName(String lastName) {
        List<String> listAllUsers = this.findAllUsers();
        int i=0;
        for (String name : listAllUsers) {
            if (name.equals(lastName)) {
                return new User(name, "firstname", "engineer");
            }
        }
        return null;
    }
}

