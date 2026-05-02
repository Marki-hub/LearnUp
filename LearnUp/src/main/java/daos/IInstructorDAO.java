/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package daos;

import java.util.List;
import java.util.Optional;
import models.Instructor;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public interface IInstructorDAO {
    ObjectId create(Instructor entity);
    Optional<Instructor> findById(ObjectId _id);
    List<Instructor> findAll(int limit);
    boolean update(Instructor entity);
    boolean deleteById(ObjectId _id);
    long deleteAll();
    List<Instructor> findByNombre(String nombre);
}
