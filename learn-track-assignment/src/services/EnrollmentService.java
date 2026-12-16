package services;

import java.util.*;
import entity.Course;
import entity.Enrollment;
import entity.Student;
import enums.EnrollmentStatus;
import exception.EntityNotFoundException;
import utils.IdGenerator;
import java.time.LocalDate;

public class EnrollmentService {
    private final List<Enrollment> enrollments=new ArrayList<>();
    private final StudentService students;
    private final CourseService courses;

    public EnrollmentService(
            StudentService s,
            CourseService c
    ){
        students=s;
        courses=c;
    }

    public Enrollment enrollStudent(
            int studentId,
            int courseId
    )throws EntityNotFoundException{

        Student s=students.findStudentById(studentId);
        Course c=courses.findCourseById(courseId);

        if(!s.isActive()||!c.isActive())
            throw new IllegalStateException("Student and course must both be active.");

        for(Enrollment e:enrollments)
            if(e.getStudentId()==studentId&&e.getCourseId()==courseId&&e.getStatus()== EnrollmentStatus.ACTIVE)
                throw new IllegalStateException("An active enrollment already exists.");

        Enrollment e=new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,courseId,
                LocalDate.now()
        );
        enrollments.add(e);
        return e;
    }
    public List<Enrollment> listForStudent(int id)throws EntityNotFoundException {students.findStudentById(id);List<Enrollment> out=new ArrayList<>();for(Enrollment e:enrollments)if(e.getStudentId()==id)out.add(e);return out;}
    public void updateStatus(int id,EnrollmentStatus status)throws EntityNotFoundException{for(Enrollment e:enrollments)if(e.getId()==id){e.setStatus(status);return;}throw new EntityNotFoundException("Enrollment "+id+" not found.");}
}