package scheduleOptimizer;


/**
 * Schedule Result uses the schedule optimization algorithm to solve a given scheduling problem
 *
 * @author Eva Schroeder
 * @version 1.0
 */

import java.util.ArrayList;

public class ScheduleResult {
    /*maxValue stores the maximum value that can be obtained by implementing the most optimal solution determined by
    the algorithm*/
    private final int maxValue;
    /*selectedActivities stores the activities that were chosen based on the optimal solution determined by the algorithm*/
    private final ArrayList<Activity> selectedActivities;

    public ScheduleResult(int maxValue, ArrayList<Activity>selectedActivities){
        this.maxValue=maxValue;
        this.selectedActivities=new ArrayList<>(selectedActivities);
    }

    public ScheduleResult(){
        this.maxValue=0;
        this.selectedActivities= new ArrayList<>();
    }

    public int getMaxValue(){
        return maxValue;
    }

    public ArrayList<Activity> getSelectedActivities(){
        return new ArrayList<>(selectedActivities);
    }

    /**
     * adds an activity to the list of activities chosen
     * @param activity activity to be added to the list
     */
    public void addActivity(Activity activity){
        selectedActivities.add(activity);
    }

    @Override
    public String toString(){
        return "Schedule Result {" + "max value= "+ maxValue+ ", selected activities: "+ selectedActivities+"}";
    }




}
