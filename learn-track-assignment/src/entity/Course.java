package entity;

public class Course {
    private int id,durationInWeeks;
    private String courseName,description;
    private boolean active=true;

    public Course(){}

    public Course(
            int id,
            String name,
            String description,
            int duration
    ){
        this.id=id;
        courseName=name;
        this.description=description;
        durationInWeeks=duration;
    }

    /** GETTER & SETTER*/
    public int getId(){
        return id;
    }

    public void setId(int v){
        id=v;
    }

    public String getCourseName(){
        return courseName;
    }

    public void setCourseName(String v){
        courseName=v;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String v){
        description=v;
    }

    public int getDurationInWeeks(){
        return durationInWeeks;
    }

    public void setDurationInWeeks(int v){
        durationInWeeks=v;
    }

    public boolean isActive(){
        return active;
    }

    public void setActive(boolean v){
        active=v;
    }
    /** FOR DEBUGGING*/
    public String toString(){
        return "ID="+id+", course="+courseName+", duration="+durationInWeeks+" weeks, active="+active;
    }
}
