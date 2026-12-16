package entity;
import enums.EnrollmentStatus;

import java.time.LocalDate;

public class Enrollment {
    private int id,studentId,courseId;
    private LocalDate enrollmentDate;
    private EnrollmentStatus status=EnrollmentStatus.ACTIVE;

    public Enrollment(){}
    public Enrollment(
            int id,
            int studentId,
            int courseId,
            LocalDate date
    ){
        this.id=id;
        this.studentId=studentId;
        this.courseId=courseId;
        enrollmentDate=date;
    }

    //    GETTER & SETTER
    public int getId(){
        return id;
    }
    public void setId(int v){
        id=v;
    }

    public int getStudentId(){
        return studentId;
    }
    public void setStudentId(int v){
        studentId=v;
    }

    public int getCourseId(){
        return courseId;
    }
    public void setCourseId(int v){
        courseId=v;
    }

    public LocalDate getEnrollmentDate(){
        return enrollmentDate;
    }
    public void setEnrollmentDate(LocalDate v){
        enrollmentDate=v;
    }

    public EnrollmentStatus getStatus(){
        return status;
    }
    public void setStatus(EnrollmentStatus v){
        status=v;
    }

    public String toString(){
        return "Enrollment ID="+id+", student="+studentId+", course="+courseId+", date="+enrollmentDate+", status="+status;
    }
}