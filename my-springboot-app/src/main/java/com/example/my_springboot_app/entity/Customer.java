package com.example.my_springboot_app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "g_GlobalClient")
public class Customer {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "ClientId")
    private int ClientId;

    @Column(name = "Name1")
    private String Name1;

    @Column(name = "FullName")
    private String FullName;

    public int getClientId() {
        return ClientId;
    }
    public void setClientId(int clientId) {
        ClientId = clientId;
    }
    public String getName1() {
        return Name1;
    }
    public void setName1(String name1) {
        Name1 = name1;
    }
    public String getFullName() {
        return FullName;
    }
    public void setFullName(String fullName) {
        FullName = fullName;
    }

    
}
