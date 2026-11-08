package com.example.Vasudeva;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

@Entity
@JsonInclude
@Table(name = "Info")
public class Contact {

    @Id
    @UuidGenerator
    @Column(name="id",unique = true,updatable = false)
    private String id;
    private String name;
    private String email;
    private String phoneno;
    private String location;
    private String type;
    private String imageurl;


   public Contact {

   }


    public Contact(String name, String id, String email, String phoneno, String location, String type, String imageurl)
       {
           this.name = name;
           this.id = id;
           this.email = email;
           this.phoneno = phoneno;
           this.location = location;
           this.type = type;
           this.imageurl = imageurl;
       }

       public String getName () {
           return name;
       }

       public void setName (String name){
           this.name = name;
       }

       public String getId () {
           return id;
       }

       public void setId (String id){
           this.id = id;
       }

       public String getEmail () {
           return email;
       }

       public void setEmail (String email){
           this.email = email;
       }

       public String getPhoneno () {
           return phoneno;
       }

       public void setPhoneno (String phoneno){
           this.phoneno = phoneno;
       }

       public String getLocation () {
           return location;
       }

       public void setLocation (String location){
           this.location = location;
       }

       public String getType () {
           return type;
       }

       public void setType (String type){
           this.type = type;
       }

       public String getImageurl () {
           return imageurl;
       }

       public void setImageurl (String imageurl){
           this.imageurl = imageurl;
       }

   }


