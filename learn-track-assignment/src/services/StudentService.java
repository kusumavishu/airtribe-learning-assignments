package services;

import  java.util.*;
import entity.Student;
import exception.EntityNotFoundException;
import utils.IdGenerator;

public class StudentService {
    private final List<Student> students=new ArrayList<>();

    public Student addStudent(
            String f,
            String l,
            String email,
            String batch
    ){
        Student s=new Student(
                IdGenerator.getNextStudentId(),
                f,
                l,
                email,batch
        );
        students.add(s);
        return s;
    }

    public Student addStudent(
            String f,
            String l,
            String batch
    ){
        return addStudent(f,l,null,batch);
    }

    public List<Student> listStudents(){
        return new ArrayList<>(students);
    }

    public Student findStudentById(int id)throws EntityNotFoundException{
        for(Student s:students)
            if(s.getId()==id)
                return s;
        throw new EntityNotFoundException("Student "+id+" not found.");
    }

    public void updateStudent(
            int id,
            String f,
            String l,
            String email,
            String batch
    )throws EntityNotFoundException{
        Student s=findStudentById(id);
        s.setFirstName(f);
        s.setLastName(l);
        s.setEmail(email);
        s.setBatch(batch);
    }

    public void deactivateStudent(int id)throws EntityNotFoundException{
        findStudentById(id).setActive(false);
    }
}
