abstract class Learner {
    private String learnerId;
    private String name;
    private int xp;

    Learner(
            String learnerId,
            String name
    ){
        this.learnerId = learnerId;
        this.name = name;
    }
}
//
//public class JavaLearner extends Learner(){
//
//}


/**
 * 4. Learner Management
 * Create a learner and assign them to the corresponding cohort.
 * Each learner should have:
 * A unique identifier and name
 * Experience points (XP) specific to their course
 * Ability to calculate and display their XP
 */