package com.mycompany.app.service;
import com.mycompany.app.dto.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.InputStreamReader;


public class Process {
    public Process(){

    }

    public void parseJSON1(){
        try{
            //Read file 
            InputStream is = getClass().getClassLoader().getResourceAsStream("events.json");

            if (is != null) {
                //Parse JSON 
                Gson gson = new Gson();
                JsonObject json = gson.fromJson(new InputStreamReader(is), JsonObject.class);

                JsonElement events = json.get("events");
                if (events != null && events.isJsonArray()) {
                    for (JsonElement event : events.getAsJsonArray()) {
                        JsonObject eventObj = event.getAsJsonObject();

                        //check safety
                        //if eventObj does not have key ; get will return null and getAsInt() will throw error 
                        if(eventObj.has("id")){

                        }
                        
                        // Get simple properties
                        int id = eventObj.get("id").getAsInt();
                        String username = eventObj.get("username").getAsString();
                        boolean active = eventObj.get("active").getAsBoolean();
                        double rating = eventObj.get("rating").getAsDouble();
                        String nickname = eventObj.get("nickname").isJsonNull() ? null : eventObj.get("nickname").getAsString();
                        
                        System.out.println("ID: " + id);
                        System.out.println("Username: " + username);
                        System.out.println("Active: " + active);
                        System.out.println("Rating: " + rating);
                        System.out.println("Nickname: " + nickname);
                        
                        // Get nested object (address)
                        JsonObject address = eventObj.get("address").getAsJsonObject();
                        String street = address.get("street").getAsString();
                        String city = address.get("city").getAsString();
                        int zipcode = address.get("zipcode").getAsInt();
                        
                        System.out.println("Street: " + street);
                        System.out.println("City: " + city);
                        System.out.println("Zipcode: " + zipcode);
                        
                        // Get array (roles)
                        for (JsonElement role : eventObj.get("roles").getAsJsonArray()) {
                            System.out.println("Role: " + role.getAsString());
                        }
                        
                        // Get nested array of objects (messages)
                        for (JsonElement msgElement : eventObj.get("messages").getAsJsonArray()) {
                            JsonObject msg = msgElement.getAsJsonObject();
                            int msgId = msg.get("id").getAsInt();
                            String content = msg.get("content").getAsString();
                            int likes = msg.get("likes").getAsInt();
                            
                            System.out.println("Message ID: " + msgId + ", Content: " + content + ", Likes: " + likes);
                        }
                        
                        // Get nested object (preferences)
                        JsonObject prefs = eventObj.get("preferences").getAsJsonObject();
                        boolean notifications = prefs.get("notifications").getAsBoolean();
                        String theme = prefs.get("theme").getAsString();
                        
                        System.out.println("Notifications: " + notifications);
                        System.out.println("Theme: " + theme);
                        
                        System.out.println("---");
                    }
                }
            }
        }
        catch(Exception e){
            System.out.println("Exception: " + e);
        }
    }

    public void parseJSON2(){
        try{
            InputStream is = getClass().getClassLoader().getResourceAsStream("events.json");

            if (is != null) {
                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode json = objectMapper.readTree(is); 
                
                JsonNode events = json.get("events");
                if (events != null && events.isArray()) {
                    for (JsonNode event : events) {

                        //check safety
                        //if eventObj does not have key ; get will return null and getAsInt() will throw error 
                        if(event.has("id")){

                        }
                        
                        // Get simple properties
                        int id = event.get("id").asInt();
                        String username = event.get("username").asText();
                        boolean active = event.get("active").asBoolean();
                        double rating = event.get("rating").asDouble();
                        String nickname = event.get("nickname").isNull() ? null : event.get("nickname").asText();
                        
                        System.out.println("ID: " + id);
                        System.out.println("Username: " + username);
                        System.out.println("Active: " + active);
                        System.out.println("Rating: " + rating);
                        System.out.println("Nickname: " + nickname);
                        
                        // Get nested object (address)
                        JsonNode address = event.get("address");
                        String street = address.get("street").asText();
                        String city = address.get("city").asText();
                        int zipcode = address.get("zipcode").asInt();
                        
                        System.out.println("Street: " + street);
                        System.out.println("City: " + city);
                        System.out.println("Zipcode: " + zipcode);
                        
                        // Get array (roles)
                        JsonNode roles = event.get("roles");
                        for (JsonNode role : roles) {
                            System.out.println("Role: " + role.asText());
                        }
                        
                        // Get nested array of objects (messages)
                        JsonNode messages = event.get("messages");
                        for (JsonNode msgNode : messages) {
                            int msgId = msgNode.get("id").asInt();
                            String content = msgNode.get("content").asText();
                            int likes = msgNode.get("likes").asInt();
                            
                            System.out.println("Message ID: " + msgId + ", Content: " + content + ", Likes: " + likes);
                        }
                        
                        // Get nested object (preferences)
                        JsonNode prefs = event.get("preferences");
                        boolean notifications = prefs.get("notifications").asBoolean();
                        String theme = prefs.get("theme").asText();
                        
                        System.out.println("Notifications: " + notifications);
                        System.out.println("Theme: " + theme);
                        
                        System.out.println("---");
                    }
                }
            } else {
                System.out.println("events.json not found in classpath");
            }
        }
        catch(Exception e){
            System.out.println("Exception: " + e);
        }
    }

    public void parseJSON3(){
        try{
            InputStream is = getClass().getClassLoader().getResourceAsStream("events.json");

            if (is != null) {
                Gson gson = new Gson();
                EventsList eventsList = gson.fromJson(new InputStreamReader(is), EventsList.class);
                
                for (Event event : eventsList.getEvents()) {
                    //check safety
                    //If json does not have the id then default value is assigned 
                    
                    // Get simple properties
                    System.out.println("ID: " + event.getId());
                    System.out.println("Username: " + event.getUsername());
                    System.out.println("Active: " + event.isActive());
                    System.out.println("Rating: " + event.getRating());
                    System.out.println("Nickname: " + event.getNickname());
                    
                    // Get nested object (address)
                    Address address = event.getAddress();
                    System.out.println("Street: " + address.getStreet());
                    System.out.println("City: " + address.getCity());
                    System.out.println("Zipcode: " + address.getZipcode());
                    
                    // Get array (roles)
                    for (String role : event.getRoles()) {
                        System.out.println("Role: " + role);
                    }
                    
                    // Get nested array of objects (messages)
                    for (Message msg : event.getMessages()) {
                        System.out.println("Message ID: " + msg.getId() + ", Content: " + msg.getContent() + ", Likes: " + msg.getLikes());
                    }
                    
                    // Get nested object (preferences)
                    Preferences prefs = event.getPreferences();
                    System.out.println("Notifications: " + prefs.isNotifications());
                    System.out.println("Theme: " + prefs.getTheme());
                    
                    System.out.println("---");
                }
            } else {
                System.out.println("events.json not found in classpath");
            }
        }
        catch(Exception e){
            System.out.println("Exception: " + e);
        }
    }

    public void parseJSON4(){
        try{
            InputStream is = getClass().getClassLoader().getResourceAsStream("events.json");

            if (is != null) {
                ObjectMapper objectMapper = new ObjectMapper();
                EventsList eventsList = objectMapper.readValue(is, EventsList.class);
                
                for (Event event : eventsList.getEvents()) {
                    //check safety
                    //If json does not have the id then default value is assigned 
                    
                    // Get simple properties
                    System.out.println("ID: " + event.getId());
                    System.out.println("Username: " + event.getUsername());
                    System.out.println("Active: " + event.isActive());
                    System.out.println("Rating: " + event.getRating());
                    System.out.println("Nickname: " + event.getNickname());
                    
                    // Get nested object (address)
                    Address address = event.getAddress();
                    System.out.println("Street: " + address.getStreet());
                    System.out.println("City: " + address.getCity());
                    System.out.println("Zipcode: " + address.getZipcode());
                    
                    // Get array (roles)
                    for (String role : event.getRoles()) {
                        System.out.println("Role: " + role);
                    }
                    
                    // Get nested array of objects (messages)
                    for (Message msg : event.getMessages()) {
                        System.out.println("Message ID: " + msg.getId() + ", Content: " + msg.getContent() + ", Likes: " + msg.getLikes());
                    }
                    
                    // Get nested object (preferences)
                    Preferences prefs = event.getPreferences();
                    System.out.println("Notifications: " + prefs.isNotifications());
                    System.out.println("Theme: " + prefs.getTheme());
                    
                    System.out.println("---");
                }
            } else {
                System.out.println("events.json not found in classpath");
            }
        }
        catch(Exception e){
            System.out.println("Exception: " + e);
        }
    }




}
