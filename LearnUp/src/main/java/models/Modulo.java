/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.List;

/**
 *
 * @author marki
 */
public class Modulo {
    private String moduleTitle;
    private Integer durationMinutes;
    private List<Resource> resources;

    public Modulo() {
    }

    public Modulo(String moduleTitle, Integer durationMinutes, List<Resource> resources) {
        this.moduleTitle = moduleTitle;
        this.durationMinutes = durationMinutes;
        this.resources = resources;
    }

    public String getModuleTitle() {
        return moduleTitle;
    }

    public void setModuleTitle(String moduleTitle) {
        this.moduleTitle = moduleTitle;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public List<Resource> getResources() {
        return resources;
    }

    public void setResources(List<Resource> resources) {
        this.resources = resources;
    }
    
    
}
