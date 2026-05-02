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
import models.Instructor;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class InstructorDAO implements IInstructorDAO{
    private final MongoCollection<Instructor> col;

    public InstructorDAO() {
        this.col = MongoClientProvider.INSTANCE.getCollection("instructors", Instructor.class);
    }

    @Override
    public ObjectId create(Instructor entity) {
        try {
            if (entity.getId() == null) {
                entity.setId(new ObjectId());
                entity.setCreatedAt(Instant.now());
                col.insertOne(entity);
                return entity.getId();
            }
        } catch (MongoException e) {
            throw new MongoException("No se logró insertar el instructor");
        }
        return entity.getId();
    }

    @Override
    public Optional<Instructor> findById(ObjectId _id) {
        try {
            Instructor instructor = col.find(Filters.eq("_id", _id)).first();
            return Optional.ofNullable(instructor);
        } catch (MongoException e) {
            throw new MongoException("Error al buscar instructor por ID");
        }
    }

    @Override
    public List<Instructor> findAll(int limit) {
        try {
            return col.find().limit(limit).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar los instructores");
        }
    }

    @Override
    public boolean update(Instructor entity) {
        try {
            entity.setUpdatedAt(Instant.now());

            var result = col.updateOne(
                Filters.eq("_id", entity.getId()),
                Updates.combine(
                    Updates.set("name", entity.getName()),
                    Updates.set("email", entity.getEmail()),
                    Updates.set("specialties", entity.getSpecialties()),
                    Updates.set("experienceYears", entity.getExperienceYears()),
                    Updates.set("bio", entity.getBio()),
                    Updates.set("contact", entity.getContact()),
                    Updates.set("coursesTaught", entity.getCoursesTaught()),
                    Updates.set("updatedAt", entity.getUpdatedAt())
                )
            );

            if (result.getMatchedCount() == 0) {
                throw new MongoException("No se encontró el instructor para actualizar");
            }
            return result.getModifiedCount() > 0;

        } catch (MongoException e) {
            throw new MongoException("Error al actualizar el instructor");
        }
    }

    @Override
    public boolean deleteById(ObjectId _id) {
        try {
            var result = col.deleteOne(Filters.eq("_id", _id));
            if (result.getDeletedCount() == 0) {
                throw new MongoException("No se logró eliminar el instructor");
            }
        } catch (MongoException e) {
            throw new MongoException("No se logró eliminar el instructor");
        }
        return true;
    }

    @Override
    public long deleteAll() {
        try {
            DeleteResult result = col.deleteMany(Filters.empty());
            return result.getDeletedCount();
        } catch (MongoException e) {
            throw new MongoException("Error al eliminar todos los instructores");
        }
    }

    @Override
    public List<Instructor> findByNombre(String nombre) {
        try {
            return col.find(Filters.eq("name", nombre)).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar por nombre");
        }
    }
}
