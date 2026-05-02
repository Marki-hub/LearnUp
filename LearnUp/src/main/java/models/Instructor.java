/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.Instant;
import java.util.List;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class Instructor {
    private ObjectId id;
    private String name;
    private String email;
    private List<String> specialties;
    private Integer experienceYears;
    private String bio;
    private Contact contact;
    private List<ObjectId> coursesTaught;
    
    @BsonProperty("creado_en")
    private Instant createdAt;
    
    @BsonProperty("actualizado_en")
    private Instant updatedAt;

    public Instructor() {
    }

    public Instructor(ObjectId id, String name, String email, List<String> specialties, Integer experienceYears, String bio, Contact contact, List<ObjectId> coursesTaught, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.specialties = specialties;
        this.experienceYears = experienceYears;
        this.bio = bio;
        this.contact = contact;
        this.coursesTaught = coursesTaught;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getSpecialties() {
        return specialties;
    }

    public void setSpecialties(List<String> specialties) {
        this.specialties = specialties;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public List<ObjectId> getCoursesTaught() {
        return coursesTaught;
    }

    public void setCoursesTaught(List<ObjectId> coursesTaught) {
        this.coursesTaught = coursesTaught;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    
}
