public class Course {
    private String courseId;
    private CourseType courseType;
    private SpecializationType specializationType;

    Course(
            CourseType courseType,
            SpecializationType specializationType
    ){
        this.courseType = courseType;
        this.specializationType = specializationType;
    }
}
