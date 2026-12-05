package scheduleOptimizer;

import java.util.ArrayList;
import java.util.HashMap;


/**
 * Schedule Optimizer is the optimization algorithm modeled after the Knapsack problem
 * <p>
 *   Schedule Optimizer seeks to achieve the most value possible for the week while remaining within the available
 *   hours and available energy constraints.
 * </p>
 *
 * @author Eva Schroeder
 * @version 1.0
 */
public class ScheduleOptimizer {
    /*activities contains a list of all of the activities to be completed in the week*/
    private ArrayList<Activity> activities;
    private int weeklyHoursLimit;
    private int dailyEnergyLimit;
    /*memoList contains the subproblem solutions for each scheduleOptimizer.State and the maximum amount of
    future value that can be obtained when at that state*/
    private HashMap<State, Integer> memoList;

    public ScheduleOptimizer(){
        activities= new ArrayList<>();
        memoList= new HashMap<>();
        weeklyHoursLimit=0;
        dailyEnergyLimit=0;
    }

    /**
     * setProblem sets the values of scheduleOptimizer.ScheduleOptimizer as defined by the given scheduling problem
     * @param problem scheduleOptimizer.SchedulingProblem being solved
     */
    public void setProblem(SchedulingProblem problem) {
        this.activities = problem.getActivities();
        this.weeklyHoursLimit= problem.getWeeklyHoursLimit();
        this.dailyEnergyLimit= problem.getDailyEnergyLimit();
        /*clear memoList between solving problems*/
        memoList.clear();
    }

    public int getWeeklyHoursLimit(){
        return weeklyHoursLimit;
    }

    public int getDailyEnergyLimit(){
        return dailyEnergyLimit;
    }

    public ArrayList<Activity> getActivities(){
        return new ArrayList<>(activities);
    }


    /**
     * optimize uses the recursive optimization strategy to solve the scheduling problem
     *
     * @param currentState the current state at which we are trying to solve the problem
     * @return scheduleOptimizer.ScheduleResult the result of using the optimization algorithm to solve the problem
     */
    public ScheduleResult optimize(State currentState) {
        int bestValue = Integer.MIN_VALUE;
        /*check if the current state passed in is valid*/
        if (currentState.isValidState()) {
            /*if so, check if the memolist already stores the solution for this state*/
            if (memoList.containsKey(currentState)) {
                /*if the solution is in the memolist, get the value already calculated*/
                int value = memoList.get(currentState);
                /*return a new scheduleOptimizer.ScheduleResult containing this value*/
                return new ScheduleResult(value, new ArrayList<Activity>());
            } else {
                /*check if on the last day (base case #1)*/
                int day = currentState.getDay();
                if (day > 6) {
                    /*get the current progress array*/
                    int[] progress = currentState.getRequirementProgress();
                    /*check if all requirements have been met*/
                    for (int i = 0; i < activities.size(); i++) {
                        /*if one of the requirements has not been met, return a new scheduleOptimizer.ScheduleResult with
                         * a very small value*/
                        if (progress[i] < activities.get(i).getMinHours()) {
                            memoList.put(currentState, Integer.MIN_VALUE);
                            return new ScheduleResult(Integer.MIN_VALUE, new ArrayList<Activity>());
                        }
                    }
                    /*if all the requirements have been met, return a new scheduleOptimizer.ScheduleResult with a value of 0
                    as no more value can be obtained*/
                    memoList.put(currentState, 0);
                    return new ScheduleResult(0, new ArrayList<Activity>());
                }
                /*check if out of hours remaining (base case #2)*/
                if (currentState.getRemainingHours() == 0) {
                    /*if so, check if all requirements have been met*/
                    int[] progress = currentState.getRequirementProgress();
                    for (int i = 0; i < activities.size(); i++) {
                        /*if one of the requirements has not been met, return a new scheduleOptimizer.ScheduleResult with
                         * a very small value*/
                        if (progress[i] < activities.get(i).getMinHours()) {
                            memoList.put(currentState, Integer.MIN_VALUE);
                            return new ScheduleResult(Integer.MIN_VALUE, new ArrayList<Activity>());
                        }
                    }
                    /*if all requirements have been met, return a new scheduleOptimizer.ScheduleResult with value of 0*/
                    memoList.put(currentState,0);
                    return new ScheduleResult(0, new ArrayList<Activity>());
                }

                /*otherwise, if not out of hours*/
                if (currentState.getRemainingHours() != 0){
                    /*check if out of energy*/
                    if (currentState.getRemainingEnergy() == 0) {
                        /*if so, get new state for the next day, resetting the energy to the daily amount*/
                        State next = new State(currentState.getDay() + 1, currentState.getRemainingHours(), dailyEnergyLimit, currentState.getRequirementProgress());
                        /*create a new scheduleOptimizer.ScheduleResult that stores result of calling optimize on the new state*/
                        ScheduleResult result= optimize(next);
                        /*add this result to the memo list*/
                        memoList.put(currentState, result.getMaxValue());
                        /*if out of energy, return result of next day*/
                        return result;
                    }
                    /*if not out of energy, try each activity that can be performed*/
                    if (currentState.getRemainingEnergy() > 0) {
                        /*boolean that tracks whether activities are possible*/
                        boolean activityPossible=false;
                        for (int i = 0; i < activities.size(); i++) {
                            Activity currentActivity = activities.get(i);
                            /*check if enough energy remaining to do an hour of this activity*/
                            if (currentState.getRemainingEnergy() >= currentActivity.getEnergyRequired()) {
                                /*if so, update values and set isPossible to true*/
                                activityPossible=true;
                                /*decrease hours remaining by 1*/
                                int newHoursRemaining = currentState.getRemainingHours() - 1;
                                /*decrease energy remaining by amount of energy required by the activity*/
                                int newEnergyRemaining = currentState.getRemainingEnergy() - currentActivity.getEnergyRequired();
                                /*create a new progress array that reflects the completion of one hour of this activity*/
                                int[] newProgress = currentState.getRequirementProgress().clone();
                                newProgress[i]++;
                                /*create a new state with these updated values*/
                                State next = new State(currentState.getDay(), newHoursRemaining, newEnergyRemaining, newProgress);
                                /*call optimize on this new state*/
                                ScheduleResult futureResult = optimize(next);
                                /*verify that futureResult is not a min integer value to avoid overflow*/
                                if(futureResult.getMaxValue()!=Integer.MIN_VALUE){
                                    /*calculate the possible value obtained by choosing this activity and its future results*/
                                    int possibleValue = currentActivity.getValue() + futureResult.getMaxValue();
                                    /*compare this value with the current best value and keep the greater of the two*/
                                    bestValue= Math.max(bestValue, possibleValue);
                                }

                            }
                        }
                        /*check if no possible activities were found*/
                        if(!activityPossible){
                            /*if so, move onto the next day*/
                            State next= new State(currentState.getDay()+1, currentState.getRemainingHours(), dailyEnergyLimit, currentState.getRequirementProgress());
                            /*call optimize on this new state*/
                            ScheduleResult result= optimize(next);
                            /*add the current state and the max value of the next state to the memo list*/
                            memoList.put(currentState, result.getMaxValue());
                            /*return the result of calling optimize on the next state*/
                            return result;
                        }
                        /*add the current state and the value it creates to the memolist*/
                        memoList.put(currentState, bestValue);
                        /*return a new scheduleOptimizer.ScheduleResult with this value*/
                        return new ScheduleResult(bestValue, new ArrayList<Activity>());
                    }
                }

            }

        }
        memoList.put(currentState, Integer.MIN_VALUE);
        return new ScheduleResult(Integer.MIN_VALUE, new ArrayList<Activity>());

    }

    /**
     * .constructs the list of activities completed based on the information from the current state
     * @param currentState state for which we are building the list
     * @return a list of completed activities
     */
    private ArrayList<Activity> createCompletedActivitiesList(State currentState){
        /*check base cases*/
        if(currentState.getDay()>6 || currentState.getRemainingHours()==0){
            /*no more activities to be added to the list*/
            return new ArrayList<Activity>();
        }
        /*get the stored optimum value for the current state that the optimizer calculated*/
        int currentValue= memoList.get(currentState);
        /*check if out of energy for the day*/
        if(currentState.getRemainingEnergy()==0){
            /*if so, move state to next day*/
            State next= new State(currentState.getDay()+1, currentState.getRemainingHours(), dailyEnergyLimit, currentState.getRequirementProgress());
            /*call the method on the new state to continue constructing the activity list*/
            return createCompletedActivitiesList(next);
        }
        /*loop through the activities to determine which one matches the optimum value and should be added to
        the completed activities list*/
        for(int i=0;i<activities.size();i++){
            Activity activity= activities.get(i);
            /*check if it is possible to do the activity*/
            if(activity.getEnergyRequired()<=currentState.getRemainingEnergy()){
                /*if so, make the new state from doing that activity*/
                int [] newProgress = currentState.getRequirementProgress().clone();
                newProgress[i]++;
                State newState = new State(currentState.getDay(), currentState.getRemainingHours()-1, currentState.getRemainingEnergy()-activity.getEnergyRequired(), newProgress);
                /*verify that this state is stored in the memo list*/
                if(memoList.containsKey(newState)){
                    if(memoList.get(newState)!=Integer.MIN_VALUE){
                        /*calculate the possible result of choosing this activity*/
                        int possible = activity.getValue() + memoList.get(newState);
                        /*check if this possible value calculated is equal to the optimum value found*/
                        if(possible==currentValue){
                            /*if so, this activity is part of the solution and should be added to the list*/
                            ArrayList<Activity> result = new ArrayList<Activity>();
                            result.add(activity);
                            /*recursively construct the rest of the list*/
                            result.addAll(createCompletedActivitiesList(newState));
                            return result;
                        }
                    }

                }

            }
        }
        /*check whether advancing to the next day maintains the optimal solution*/
        State nextDay= new State(currentState.getDay()+1, currentState.getRemainingHours(), dailyEnergyLimit, currentState.getRequirementProgress());
        if(memoList.containsKey(nextDay) && memoList.get(nextDay)==currentValue){
            /*if so, call create list method on the next day*/
            return createCompletedActivitiesList(nextDay);
        }
        /*return an empty list if no activity is found that matches the optimal solution*/
        return new ArrayList<Activity>();
    }

    /**
     * solves a scheduling problem beginning at a starting state
     * @return scheduleOptimizer.ScheduleResult containing the max value calculated and the list of activities completed
     */
    public ScheduleResult solve(){
        /*create a starting state*/
        State startingState= new State(0, weeklyHoursLimit, dailyEnergyLimit, new int[activities.size()]);
        /*call optimize on the starting state and store the result*/
        ScheduleResult valueResult= optimize(startingState);
        /*generate the list of completed activities based on the result*/
        ArrayList<Activity>activitiesCompleted= createCompletedActivitiesList(startingState);
        /*return the result containing the value achieved and the activities completed*/
        return new ScheduleResult(valueResult.getMaxValue(), activitiesCompleted);

    }


}
