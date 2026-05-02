/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.learnup;

import com.mongodb.MongoException;
import config.MongoClientProvider;
import daos.CourseDAO;
import daos.ICourseDAO;
import daos.IInstructorDAO;
import daos.IStudentDAO;
import daos.InstructorDAO;
import daos.StudentDAO;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import models.Contact;
import models.Courses;
import models.Instructor;
import models.Settings;
import models.Student;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class LearnUp {

    public static void main(String[] args) {
        try {
            MongoClientProvider.INSTANCE.init();
            ICourseDAO courseDAO = new CourseDAO();
            System.out.println("Conexión a MongoDB inicializada correctamente.\n");

            // --- CREAR ---
            System.out.println(">>> Ejecutando: Crear Curso");
            Courses nuevoCurso = new Courses();
            nuevoCurso.setTitle("Arquitectura de Software y Modelado UML");
            nuevoCurso.setDescription("Aprende a diseñar sistemas robustos y utilizar diagramas de secuencia y casos de uso.");
            nuevoCurso.setCategory("Ingeniería de Software");
            nuevoCurso.setPrice(59.99);
            nuevoCurso.setRating(5.0);
            nuevoCurso.setTags(new ArrayList<>(List.of("Arquitectura", "UML", "Diseño")));
            
            ObjectId idGenerado = courseDAO.create(nuevoCurso); 
            System.out.println("Curso creado exitosamente con ID: " + idGenerado + "\n");
            
            System.out.println(">>> Ejecutando: Crear Segundo Curso");
            Courses cursoCiber = new Courses();
            cursoCiber.setTitle("Ciberseguridad Práctica: OWASP Top 10");
            cursoCiber.setDescription("Análisis técnico de vulnerabilidades y exploits, con enfoque en mitigación de riesgos y Security Misconfiguration.");
            cursoCiber.setCategory("Seguridad Informática");
            cursoCiber.setPrice(49.99);
            cursoCiber.setRating(4.8);
            cursoCiber.setTags(new ArrayList<>(List.of("Ciberseguridad", "OWASP", "Vulnerabilidades")));

ObjectId idCiber = courseDAO.create(cursoCiber); 
System.out.println("Curso creado exitosamente con ID: " + idCiber + "\n");

            // --- LEER POR _id ---
            System.out.println(">>> Ejecutando: Leer por _id");
            // Retorna un Optional<Course>
            Optional<Courses> cursoLeido = courseDAO.findById(idGenerado); 
            if (cursoLeido.isPresent()) {
                Courses c = cursoLeido.get();
                System.out.println("Curso encontrado: " + c.getTitle() + " | Precio original: $" + c.getPrice() + "\n");
                
                // --- ACTUALIZAR ---
                System.out.println(">>> Ejecutando: Actualizar");
                c.setPrice(45.00); // Modificamos el precio
                c.setCategory("Ingeniería de Requisitos y Software");
                
                boolean actualizado = courseDAO.update(c); 
                if (actualizado) {
                    System.out.println("Curso actualizado exitosamente.");
                    Optional<Courses> cursoActualizado = courseDAO.findById(idGenerado);
                    System.out.println("Nuevo precio verificado en BD: $" + cursoActualizado.get().getPrice() + "\n");
                }
            } else {
                System.out.println("No se encontró el curso con ID: " + idGenerado + "\n");
            }

            // --- LISTAR TODOS ---
            System.out.println(">>> Ejecutando: Listar todos (Límite de 10 resultados)");
            List<Courses> listaCursos = courseDAO.findAll(10);
            if (listaCursos.isEmpty()) {
                System.out.println("La lista de cursos está vacía.");
            } else {
                for (Courses c : listaCursos) {
                    System.out.println(" - ID: " + c.getId() + " | Título: " + c.getTitle() + " | Actualizado: " + c.getUpdatedAt());
                }
            }
            System.out.println();

            // --- ELIMINAR POR _id ---
            System.out.println(">>> Ejecutando: Eliminar por _id");
            boolean eliminado = courseDAO.deleteById(idGenerado); 
            if (eliminado) {
                System.out.println("Curso con ID " + idGenerado + " eliminado correctamente.\n");
            }

            Optional<Courses> cursoPostEliminacion = courseDAO.findById(idGenerado);
            if (cursoPostEliminacion.isEmpty()) {
                System.out.println("Verificación exitosa: El curso ya no existe en la base de datos.");
            }
            
            // --- CREAR INSTRUCTOR ---
            System.out.println(">>> Ejecutando: Crear Instructor");
            IInstructorDAO instructorDAO = new InstructorDAO();

            Instructor nuevoInstructor = new Instructor();
            nuevoInstructor.setName("Martín Bernal");
            nuevoInstructor.setEmail("martin.bernal@itson.edu.mx");
            nuevoInstructor.setSpecialties(new ArrayList<>(List.of("Bases de Datos Avanzadas", "MongoDB", "Java")));
            nuevoInstructor.setExperienceYears(8);
            nuevoInstructor.setBio("Especialista en bases de datos ");

            // Llenando el documento embebido 'Contact'
            Contact contacto = new Contact();
            contacto.setPhone("6441234567");
            contacto.setLinkedin("linkedin.com/in/mbernal");
            contacto.setWebsite("mbernal.dev");
            nuevoInstructor.setContact(contacto);

            ObjectId idInstructor = instructorDAO.create(nuevoInstructor);
            System.out.println("Instructor creado exitosamente con ID: " + idInstructor + "\n");


            // --- CREAR ESTUDIANTE ---
            System.out.println(">>> Ejecutando: Crear Estudiante");
            IStudentDAO studentDAO = new StudentDAO();

            Student nuevoEstudiante = new Student();
            nuevoEstudiante.setName("Marcos Nuñez");
            nuevoEstudiante.setEmail("marcos.nunez@potros.itson.edu.mx");
            nuevoEstudiante.setInterest(new ArrayList<>(List.of("Ciberseguridad", "Diseño UI/UX", "Desarrollo Backend")));
            nuevoEstudiante.setEnrolledCourses(new ArrayList<>());

            // Llenando el documento embebido 'Settings'
            Settings preferencias = new Settings();
            preferencias.setDarkMode(true);
            preferencias.setNotifications(true);
            preferencias.setLanguage("es-MX");
            nuevoEstudiante.setSettings(preferencias);

            ObjectId idEstudiante = studentDAO.create(nuevoEstudiante);
            System.out.println("Estudiante creado exitosamente con ID: " + idEstudiante + "\n");

        } catch (MongoException e) {
            System.err.println("Error de base de datos en la ejecución: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }
        
    }
}
