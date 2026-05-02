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
public class Courses {
    private ObjectId id; 
    private String title; 
    private String description; 
    private String category; 
    private ObjectId instructorId; 
    private Double price; 
    private Double rating; 
    private List<String> tags; 
    private List<Modulo> modules;
    
    @BsonProperty("creado_en")
    private Instant createdAt;
    
    @BsonProperty("actualizado_en")
    private Instant updatedAt;

    public Courses() {
    }

    public Courses(ObjectId id, String title, String description, String category, ObjectId instructorId, Double price, Double rating, List<String> tags, List<Modulo> modules, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.instructorId = instructorId;
        this.price = price;
        this.rating = rating;
        this.tags = tags;
        this.modules = modules;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public ObjectId getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(ObjectId instructorId) {
        this.instructorId = instructorId;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<Modulo> getModules() {
        return modules;
    }

    public void setModules(List<Modulo> modules) {
        this.modules = modules;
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
