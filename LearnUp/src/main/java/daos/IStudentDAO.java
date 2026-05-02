/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package daos;

import java.util.List;
import java.util.Optional;
import models.Student;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public interface IStudentDAO {
    ObjectId create(Student entity);
    Optional<Student> findById(ObjectId _id);
    List<Student> findAll(int limit);
    boolean update(Student entity);
    boolean deleteById(ObjectId _id);
    long deleteAll();
    List<Student> findByNombre(String nombre);
}
