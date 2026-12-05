package scheduleOptimizer;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SchedulingProblemTest {
    @Test
    public void testSchedulingProblemConstructor() {
        ArrayList<Activity> activities = new ArrayList<>();

        SchedulingProblem problem = new SchedulingProblem(activities, 40, 5);

        assertEquals(40, problem.getWeeklyHoursLimit());

        assertEquals(5, problem.getDailyEnergyLimit());
    }
}
