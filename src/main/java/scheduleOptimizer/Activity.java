package scheduleOptimizer;


/**
 * scheduleOptimizer.Activity class describes an activity
 * <p>
 *  *scheduleOptimizer.Activity has a name, a value earned by completing the activity, a number of
 *  * hours required to complete the activity, an amount of energy required to complete the activity, and a number of
 *  * hours that must be spent on the activity
 * </p>
 *
 * @author Eva Schroeder
 * @version 1.0
 */
public class Activity {
    private String name;
    private int value;
    private int energyRequired;
    private int minHours;

    public Activity(String name, int value, int energyRequired, int minHours){
        this.name=name;
        this.value=value;
        this.energyRequired=energyRequired;
        this.minHours=minHours;
    }

    public String getName(){
        return name;
    }
    public int getValue(){
        return value;
    }

    public int getEnergyRequired(){
        return energyRequired;
    }
    public int getMinHours(){
        return minHours;
    }

    @Override
    public String toString(){
        return "activity: "+ getName()+" ";
    }

}

