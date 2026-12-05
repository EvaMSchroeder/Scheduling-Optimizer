package scheduleOptimizer;


/**
 * scheduleOptimizer.State stores the information regarding the current state of the program
 * <p>
 *     scheduleOptimizer.State contains a number representing the current day of the week, the number of hours left in the week to complete
 *     activities, the amount of energy left for the day, and an array tracking the progress made towards completing
 *     various activity requirements
 * </p>
 *
 * @author Eva Schroeder
 * @version 1.0
 */

import java.util.Arrays;
import java.util.Objects;

public class State {
    /*all fields are final as they should not be changed: instead a new state should be created with updated values*/
    /*day is an integer between 0 and 6 inclusive, with 0 representing Sunday and 6 representing Saturday and
    increasing sequentially through the week*/
    private final int day;
    private final int remainingHours;
    private final int remainingEnergy;
    /*requirementProgress is an array containing the number of hours completed for each activity for which there is a
    required number of hours in the week*/
    /*the indices of requirementProgress align with those of the elements of the activity list*/
    private final int [] requirementProgress;

    public State(int day, int remainingHours, int remainingEnergy, int[] requirementProgress){
        this.day=day;
        this.remainingHours=remainingHours;
        this.remainingEnergy=remainingEnergy;
        /*pass in a copy, rather than handling the requirementProgress array directly and potentially altering
        its contents
         */
        this.requirementProgress=Arrays.copyOf(requirementProgress, requirementProgress.length);
    }

    public int getDay(){
        return day;
    }
    public int getRemainingHours(){
        return remainingHours;
    }
    public int getRemainingEnergy(){
        return remainingEnergy;
    }
    public int [] getRequirementProgress(){
        /*again return a copy of the array, rather than the actual array*/
        return Arrays.copyOf(requirementProgress, requirementProgress.length);
    }

    /**
     * equals method determines whether two objects have the same scheduleOptimizer.State information
     * @param o   the reference object with which to compare.
     * @return boolean true if the two objects are equal, otherwise false
     */
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        State state = (State) o;
        /*check that all of the fields of the first object are equal to the fields of the second object*/
        return day == state.day && remainingHours == state.remainingHours && remainingEnergy == state.remainingEnergy && Arrays.equals(requirementProgress, state.requirementProgress);
    }

    /**
     * toString method returns a String representation of the current state of the program
     * @return result String that contains the information regarding the state
     */
    public String toString(){
        String result="Day = "+ getDay() + "  Hours = " + getRemainingHours() + "  Energy = " + getRemainingEnergy();
        result+="  Progress = [";
        for(int i=0;i<requirementProgress.length-1;i++){
            result+= getRequirementProgress()[i]+",";
        }
        result+=getRequirementProgress()[requirementProgress.length-1]+"]";
        return result;
    }


    /**
     * hashCode method creates a unique hash code identifier for the current state, based on its information
     * @return int representing the hash code for the current state
     */
    public int hashCode() {
        return Objects.hash(day, remainingHours, remainingEnergy, Arrays.hashCode(requirementProgress));
    }


    /**
     * isValidState checks whether the current state is valid based on the information contained in its field
     * @return boolean true if it is a valid state, otherwise return false
     */
    public boolean isValidState(){
        boolean isValid=true;
        /*check if the day is within the range of 0 to 6*/
        if(day<0 || day>7){
            isValid=false;
        }
        /*check if there is less than 0 hours remaining*/
        if(remainingHours<0){
            isValid=false;
        }
        /*check if there is less than 0 energy remaining*/
        if(remainingEnergy<0){
            isValid=false;
        }
        return isValid;
    }


}
