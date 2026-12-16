package entity;

public class Student extends Person {
    private String batch;
    private boolean active=true;

    public Student(){}
    public Student(
            int id,
            String first,
            String last,
            String email,
            String batch
    ){
        super(id,first,last,email);
        this.batch=batch;
    }

    public Student(
            int id,
            String first,
            String last,
            String batch
    ){
        this(id,first,last,null,batch);
    }

    public String getBatch(){
        return batch;
    }
    public void setBatch(String v){
        batch=v;
    }

    public boolean isActive(){
        return active;
    }
    public void setActive(boolean v){
        active=v;
    }

    @Override
    public String getDisplayName(){
        return "Student: "+ super.getDisplayName();
    }
    @Override
    public String toString(){
        return "ID="+getId()+", name="+getDisplayName()+", email="+getEmail()+", batch="+batch+", active="+active;
    }
}
