/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import com.mongodb.MongoException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import config.MongoClientProvider;
import java.sql.Date;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import models.Student;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class StudentDAO implements IStudentDAO{
    private final MongoCollection<Student> col;

    public StudentDAO() {
        this.col = MongoClientProvider.INSTANCE.getCollection("students", Student.class);
    }

    @Override
    public ObjectId create(Student entity) {
        try {
            if (entity.getId() == null) {
                entity.setId(new ObjectId());
                entity.setCreatedAt(Instant.now());
                col.insertOne(entity);
                return entity.getId();
            }
        } catch (MongoException e) {
            throw new MongoException("No se logró insertar el estudiante");
        }
        return entity.getId();
    }

    @Override
    public Optional<Student> findById(ObjectId _id) {
        try {
            Student student = col.find(Filters.eq("_id", _id)).first();
            return Optional.ofNullable(student);
        } catch (MongoException e) {
            throw new MongoException("Error al buscar estudiante por ID");
        }
    }

    @Override
    public List<Student> findAll(int limit) {
        try {
            return col.find().limit(limit).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar los estudiantes");
        }
    }

    @Override
    public boolean update(Student entity) {
        try {
            entity.setUpdatedAt(Instant.now());

            var result = col.updateOne(
                Filters.eq("_id", entity.getId()),
                Updates.combine(
                    Updates.set("name", entity.getName()),
                    Updates.set("email", entity.getEmail()),
                    Updates.set("enrolledCourses", entity.getEnrolledCourses()),
                    Updates.set("interests", entity.getInterest()),
                    Updates.set("settings", entity.getSettings()),
                    Updates.set("updatedAt", entity.getUpdatedAt())
                )
            );

            if (result.getMatchedCount() == 0) {
                throw new MongoException("No se encontró el estudiante para actualizar");
            }
            return result.getModifiedCount() > 0;

        } catch (MongoException e) {
            throw new MongoException("Error al actualizar el estudiante");
        }
    }

    @Override
    public boolean deleteById(ObjectId _id) {
        try {
            var result = col.deleteOne(Filters.eq("_id", _id));
            if (result.getDeletedCount() == 0) {
                throw new MongoException("No se logró eliminar el estudiante");
            }
        } catch (MongoException e) {
            throw new MongoException("No se logró eliminar el estudiante");
        }
        return true;
    }

    @Override
    public long deleteAll() {
        try {
            DeleteResult result = col.deleteMany(Filters.empty());
            return result.getDeletedCount();
        } catch (MongoException e) {
            throw new MongoException("Error al eliminar todos los estudiantes");
        }
    }

    @Override
    public List<Student> findByNombre(String nombre) {
        try {
            return col.find(Filters.eq("name", nombre)).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar por nombre");
        }
    }
}
