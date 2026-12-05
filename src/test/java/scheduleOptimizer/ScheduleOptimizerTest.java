package scheduleOptimizer;


import java.util.ArrayList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ScheduleOptimizerTest {

    @Test
    public void testSetProblem(){
        Activity a1= new Activity("study", 10, 1, 1);
        Activity a2= new Activity("exercise", 5,3, 0);
        ArrayList<Activity>activities= new ArrayList<>();
        activities.add(a1);
        activities.add(a2);
        SchedulingProblem testProblem = new SchedulingProblem(activities, 35, 10);

        ScheduleOptimizer optimizer= new ScheduleOptimizer();
        optimizer.setProblem(testProblem);

        assertEquals(35, optimizer.getWeeklyHoursLimit());
        assertEquals(10, optimizer.getDailyEnergyLimit());
        assertEquals(2, optimizer.getActivities().size());

    }

    @Test
    public void testNoHoursRemaining(){
        ArrayList<Activity> activities = new ArrayList<>();
        activities.add(new Activity("Study", 10, 1, 0));

        SchedulingProblem problem = new SchedulingProblem(activities, 10, 5);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        /*current state is out of hours*/
        State state = new State(0, 0, 5, new int[]{0});

        ScheduleResult result = optimizer.optimize(state);

        /*should return 0, no more value possible if out of hours*/
        assertEquals(0, result.getMaxValue());
    }

    @Test
    public void testEndOfWeekRequirementsMet() {
        ArrayList<Activity> activities = new ArrayList<>();

        Activity study = new Activity("Study", 10, 1, 2);
        activities.add(study);

        SchedulingProblem problem = new SchedulingProblem(activities, 10, 5);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        /*on the last day, the requirement for studying (2 hrs) has been met*/
        State state = new State(7, 5, 5, new int[]{2});

        ScheduleResult result = optimizer.optimize(state);

        /*should return 0, no more value possible at end of last day*/
        assertEquals(0, result.getMaxValue());
    }

    @Test
    public void testEndOfWeekRequirementsNotMet() {
        ArrayList<Activity> activities = new ArrayList<>();

        Activity study = new Activity("Study", 10, 1, 2);
        activities.add(study);

        SchedulingProblem problem = new SchedulingProblem(activities, 10, 5);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        /*on the last day, the requirement for studying (2 hrs) has not been met*/
        State state = new State(7, 5, 5, new int[]{1});

        ScheduleResult result = optimizer.optimize(state);

        /*should return a very small value if requirements not met*/
        assertEquals(Integer.MIN_VALUE, result.getMaxValue());
    }

    @Test
    public void testSingleActivityChosen(){
        ArrayList<Activity> activities = new ArrayList<>();
        activities.add(new Activity("Study", 10, 1, 0));

        SchedulingProblem problem = new SchedulingProblem(activities, 1, 1);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        ScheduleResult result = optimizer.solve();
        /*checks that the value is 10*/
        assertEquals(10, result.getMaxValue());
        /*checks that study was added to the selected activities list*/
        assertEquals(1, result.getSelectedActivities().size());
    }

    @Test
    public void testChoosesBestActivity(){
        ArrayList<Activity> activities = new ArrayList<>();
        activities.add(new Activity("Study", 10, 1,0));
        activities.add(new Activity("TV", 5, 1, 0));

        SchedulingProblem problem = new SchedulingProblem(activities, 1, 1);
        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        ScheduleResult result = optimizer.solve();

        /*checks that study was chosen, therefore giving a max value of 10*/
        assertEquals(10, result.getMaxValue());
        /*checks that study was added to list of activities*/
        assertEquals(1, result.getSelectedActivities().size());
    }

    @Test
    public void testRequirementSatisfied(){
        ArrayList<Activity> activities = new ArrayList<>();
        activities.add(new Activity("Study", 10, 1,0));
        activities.add(new Activity("Exercise", 5, 1, 1));

        SchedulingProblem problem = new SchedulingProblem(activities, 1, 1);
        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        ScheduleResult result = optimizer.solve();

        /*checks that exercise was chosen to fulfill its requirement*/
        assertEquals(5, result.getMaxValue());
        /*checks that exercise was added to list of activities*/
        assertEquals(1, result.getSelectedActivities().size());
    }

    @Test
    public void testOutOfEnergyGoToNextDay(){
        ArrayList<Activity> activities = new ArrayList<>();
        activities.add(new Activity("Study", 10, 1,0));
        activities.add(new Activity("Exercise", 5, 1, 1));

        SchedulingProblem problem = new SchedulingProblem(activities, 5, 1);
        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);
        /*out of energy for the day*/
        State state = new State(0, 2,0,new int[]{0,0});
        ScheduleResult result = optimizer.optimize(state);

        /*verify that it doesn't stop running*/
        assertTrue(result.getMaxValue() > 0);
    }

    @Test
    public void testNoActivityPossible() {
        ArrayList<Activity> activities = new ArrayList<>();

        activities.add(new Activity("Study", 10, 5, 0));
        activities.add(new Activity("Exercise", 5, 6, 0));

        SchedulingProblem problem = new SchedulingProblem(activities, 5, 4);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        ScheduleResult result = optimizer.solve();
        /*checks that value is 0 as no activity can be chosen*/
        assertEquals(0, result.getMaxValue());
    }

    @Test
    public void testActivityCanBeRepeated() {
        ArrayList<Activity> activities = new ArrayList<>();

        activities.add(new Activity("Study", 10, 1, 0));

        SchedulingProblem problem = new SchedulingProblem(activities, 3, 3);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        ScheduleResult result = optimizer.solve();

        /*checks that study was done 3 times until daily energy limit was met*/
        assertEquals(30, result.getMaxValue());
    }

    @Test
    public void testFollowsEnergyConstraint() {
        ArrayList<Activity> activities = new ArrayList<>();

        activities.add(new Activity("Hard Task", 100, 5, 0));
        activities.add(new Activity("Easy Task", 10, 1, 0));

        SchedulingProblem problem = new SchedulingProblem(activities, 1, 1);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();optimizer.setProblem(problem);

        ScheduleResult result = optimizer.solve();

        /*check that easy task was done, as hard task requires more energy than the daily energy limit*/
        assertEquals(10, result.getMaxValue());
    }

    @Test
    public void testSolveReturnsActivityList() {
        ArrayList<Activity> activities = new ArrayList<>();

        Activity study = new Activity("Study", 10, 1, 0);

        activities.add(study);

        SchedulingProblem problem = new SchedulingProblem(activities, 2, 2);

        ScheduleOptimizer optimizer = new ScheduleOptimizer();
        optimizer.setProblem(problem);

        ScheduleResult result = optimizer.solve();
        /*checks that study was done twice*/
        assertEquals(20, result.getMaxValue());
        /*checks that study was added to the activities list*/
        assertFalse(result.getSelectedActivities().isEmpty());
        /*checks that study was added twice, as it was done twice*/
        assertEquals(2, result.getSelectedActivities().size());
    }


}
