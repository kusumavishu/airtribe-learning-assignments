package utils;

public final class IdGenerator {
    private static int student=1000, course=2000, enrollment=3000;

    private IdGenerator(){}
    public static int getNextStudentId(){
        return ++student;
    }

    public static int getNextCourseId(){
        return ++course;
    }

    public static int getNextEnrollmentId(){
        return ++enrollment;
    }
}

