/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package daos;

import java.util.List;
import java.util.Optional;
import models.Courses;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public interface ICourseDAO {
    ObjectId create(Courses entity);
    Optional<Courses> findById(ObjectId _id);
    List<Courses> findAll(int limit);
    boolean update(Courses entity);
    boolean deleteById(ObjectId _id);
    long deleteAll();
    List<Courses> findByNombre(String nombre); 
    List<Courses> findByCategoria(String categoria);
}
