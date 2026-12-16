import java.util.*;

import entity.Course;
import entity.Student;
import enums.EnrollmentStatus;
import exception.EntityNotFoundException;
import exception.InvalidInputException;
import services.CourseService;
import services.EnrollmentService;
import services.StudentService;
import utils.InputValidator;

public class Main {
    private final Scanner in=new Scanner(System.in);
    private final StudentService students=new StudentService();
    private final CourseService courses=new CourseService();
    private final EnrollmentService enrollments=new EnrollmentService(students,courses);

    public static void main(String[] args){
        new Main().run();
    }

    private void run(){
        boolean running=true;
        while(running){
            System.out.println("\n=== LEARNTRACK ===\n1 Add student\n2 List students\n3 Search student\n4 Update student\n5 Deactivate student\n6 Add course\n7 List courses\n8 Change course status\n9 Enroll student\n10 Student enrollments\n11 Update enrollment status\n0 Exit");
            System.out.print("Choice: ");
            String choice=in.nextLine().trim();

            try{
                switch(choice){
                    case "1"->addStudent();
                    case "2"->students.listStudents().forEach(System.out::println);
                    case "3"->System.out.println(students.findStudentById(number("Student ID: ")));
                    case "4"->updateStudent();
                    case "5"->{students.deactivateStudent(number("Student ID: "));System.out.println("Student deactivated.");}
                    case "6"->addCourse();
                    case "7"->courses.listCourses().forEach(System.out::println);
                    case "8"->courseStatus();
                    case "9"->System.out.println(enrollments.enrollStudent(number("Student ID: "),number("Course ID: ")));
                    case "10"->enrollments.listForStudent(number("Student ID: ")).forEach(System.out::println);
                    case "11"->enrollmentStatus();
                    case "0"->running=false;
                    default->System.out.println("Invalid menu option.");
                }
            }catch(EntityNotFoundException|InvalidInputException|IllegalStateException ex){
                System.out.println("Error: "+ex.getMessage());
            }catch(Exception ex){
                System.out.println("Unexpected error. Please try again.");
            }
        }
        in.close();
    }

    private String required(String label)throws InvalidInputException{
        System.out.print(label);
        return InputValidator.required(in.nextLine(),label);
    }

    private String optional(String label){
        System.out.print(label);
        return in.nextLine().trim();
    }

    private int number(String label)throws InvalidInputException{
        System.out.print(label);
        return InputValidator.positiveInt(in.nextLine(),label);
    }

    private void addStudent()throws InvalidInputException{
        String f=required("First name: "),
                l=required("Last name: "),
                email=optional("Email (optional): "),
                batch=required("Batch: ");

        Student s=email.isEmpty()?students.addStudent(f,l,batch):students.addStudent(f,l,email,batch);
        System.out.println("Added: "+s);
    }

    private void updateStudent()throws InvalidInputException,EntityNotFoundException{
        int id=number("Student ID: ");
        students.updateStudent(
                id,
                required("First name: "),
                required("Last name: "),
                optional("Email: "),
                required("Batch: ")
        );
        System.out.println("Student updated.");
    }
    private void addCourse()throws InvalidInputException{
        Course c=courses.addCourse(
                required("Course name: "),
                required("Description: "),
                number("Duration in weeks: ")
        );
        System.out.println("Added: "+c);
    }

    private void courseStatus()throws InvalidInputException,EntityNotFoundException{
        int id=number("Course ID: ");
        String s=required("A=activate, D=deactivate: ");
        if(s.equalsIgnoreCase("A"))
            courses.setActive(id,true);
        else if(s.equalsIgnoreCase("D"))
            courses.setActive(id,false);
        else throw new InvalidInputException("Choose A or D.");
        System.out.println("Course status updated...!.");
    }

    private void enrollmentStatus()throws InvalidInputException, EntityNotFoundException {
        int id=number("Enrollment ID: ");
        String s=required("C=completed, X=cancelled: ");
        if(s.equalsIgnoreCase("C"))
            enrollments.updateStatus(id, EnrollmentStatus.COMPLETED);
        else if(s.equalsIgnoreCase("X"))
            enrollments.updateStatus(id,EnrollmentStatus.CANCELLED);
        else throw new InvalidInputException("Choose C or X.");
        System.out.println("Enrollment updated.");
    }
}