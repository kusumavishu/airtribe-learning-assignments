package entity;

public class Trainer extends Person {
    private String specialization;

    public Trainer(
            int id,
            String f,
            String l,
            String e,
            String s
    ){
        super(id,f,l,e);
        specialization=s;
    }

    public String getSpecialization(){
        return specialization;
    }
    public void setSpecialization(String v){
        specialization=v;
    }

    @Override
    public String getDisplayName(){
        return "Trainer: "+ super.getDisplayName();
    }
}
