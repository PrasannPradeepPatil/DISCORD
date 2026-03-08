package com.mycompany.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {
    private int id;
    private String username;
    private boolean active;
    private double rating;
    private String nickname;
    private Address address;
    private List<String> roles;
    private List<Message> messages;
    private Preferences preferences;
}