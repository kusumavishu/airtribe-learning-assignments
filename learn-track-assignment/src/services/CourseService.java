package services;

import java.util.*;
import entity.Course;
import exception.EntityNotFoundException;
import utils.IdGenerator;

public class CourseService {
    private final List<Course> courses=new ArrayList<>();

    public Course addCourse(
            String name,
            String description,
            int weeks
    ){
        Course c=new Course(IdGenerator.getNextCourseId(),name,description,weeks);
        courses.add(c);
        return c;
    }

    public List<Course> listCourses(){
        return new ArrayList<>(courses);
    }

    public Course findCourseById(int id)throws EntityNotFoundException {
        for(Course c:courses)
            if(c.getId()==id)
                return c;
        throw new EntityNotFoundException("Course "+id+" not found.");
    }

    public void setActive(int id,boolean active)throws EntityNotFoundException{
        findCourseById(id).setActive(active);
    }
}
