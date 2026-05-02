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
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import models.Courses;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class CourseDAO implements ICourseDAO{
    private final MongoCollection<Courses> col;

    public CourseDAO() {
        this.col = MongoClientProvider.INSTANCE.getCollection("courses", Courses.class);
    }

    @Override
    public ObjectId create(Courses entity) {
        try {
            if (entity.getId() == null) {
                entity.setId(new ObjectId());
                entity.setCreatedAt(Instant.now());
                col.insertOne(entity);
                return entity.getId();
            }
        } catch (MongoException e) {
            throw new MongoException("No se logró insertar el curso");
        }
        return entity.getId();
    }

    @Override
    public Optional<Courses> findById(ObjectId _id) {
        try {
            Courses course = col.find(Filters.eq("_id", _id)).first();
            return Optional.ofNullable(course);
        } catch (MongoException e) {
            throw new MongoException("Error al buscar curso por ID");
        }
    }

    @Override
    public List<Courses> findAll(int limit) {
        try {
            return col.find().limit(limit).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar los cursos");
        }
    }

    @Override
    public boolean update(Courses entity) {
        try {
            entity.setUpdatedAt(Instant.now());

            var result = col.updateOne(
                Filters.eq("_id", entity.getId()),
                Updates.combine(
                    Updates.set("title", entity.getTitle()),
                    Updates.set("description", entity.getDescription()),
                    Updates.set("category", entity.getCategory()),
                    Updates.set("instructorId", entity.getInstructorId()),
                    Updates.set("price", entity.getPrice()),
                    Updates.set("rating", entity.getRating()),
                    Updates.set("tags", entity.getTags()),
                    Updates.set("modules", entity.getModules()),
                    Updates.set("updatedAt", entity.getUpdatedAt())
                )
            );

            if (result.getMatchedCount() == 0) {
                throw new MongoException("No se encontró el curso para actualizar");
            }
            return result.getModifiedCount() > 0;

        } catch (MongoException e) {
            throw new MongoException("Error al actualizar el curso");
        }
    }

    @Override
    public boolean deleteById(ObjectId _id) {
        try {
            var result = col.deleteOne(Filters.eq("_id", _id));
            if (result.getDeletedCount() == 0) {
                throw new MongoException("No se logró eliminar el curso");
            }
        } catch (MongoException e) {
            throw new MongoException("No se logró eliminar el curso");
        }
        return true;
    }

    @Override
    public long deleteAll() {
        try {
            DeleteResult result = col.deleteMany(Filters.empty());
            return result.getDeletedCount();
        } catch (MongoException e) {
            throw new MongoException("Error al eliminar todos los cursos");
        }
    }

    @Override
    public List<Courses> findByNombre(String nombre) {
        try {
            return col.find(Filters.eq("title", nombre)).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar por nombre");
        }
    }

    @Override
    public List<Courses> findByCategoria(String categoria) {
        try {
            return col.find(Filters.eq("category", categoria)).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new MongoException("Error al buscar por categoría");
        }
    }
}

