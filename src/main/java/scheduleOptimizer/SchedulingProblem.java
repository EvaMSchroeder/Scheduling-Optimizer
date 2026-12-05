package scheduleOptimizer;


/**
 * Scheduling problem describes the problem we're attempting to solve using the schedule optimizer
 * <p>
 *     A scheduling problem has a list of activities to be completed, a number of available hours for the week, and
 *     an amount of energy available each day.
 * </p>
 *
 * @author Eva Schroeder
 * @version 1.0
 */

import java.util.ArrayList;

public class SchedulingProblem {
    private final ArrayList<Activity> activities;
    private final int weeklyHoursLimit;
    private final int dailyEnergyLimit;

    public SchedulingProblem(ArrayList<Activity>activities, int weeklyHoursLimit, int dailyEnergyLimit){
        this.activities=new ArrayList<>(activities);
        this.weeklyHoursLimit=weeklyHoursLimit;
        this.dailyEnergyLimit=dailyEnergyLimit;
    }
    public ArrayList<Activity> getActivities(){
        return new ArrayList<>(activities);
    }
    public int getWeeklyHoursLimit(){
        return weeklyHoursLimit;
    }
    public int getDailyEnergyLimit(){
        return dailyEnergyLimit;
    }

    @Override
    public String toString(){
        return "Scheduling Problem {"+ "activities: "+ activities + ", weekly hours limit= "+ weeklyHoursLimit+", daily energy limit= "+ dailyEnergyLimit+ "}";
    }
}
