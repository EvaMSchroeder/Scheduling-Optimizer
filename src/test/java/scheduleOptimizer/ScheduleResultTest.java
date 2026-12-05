package scheduleOptimizer;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScheduleResultTest {
    @Test
    public void testScheduleResultConstructor() {
        ArrayList<Activity> activities = new ArrayList<>();

        ScheduleResult result = new ScheduleResult(50, activities);

        assertEquals(50, result.getMaxValue());
        assertEquals(0, result.getSelectedActivities().size());
    }

    @Test
    public void testAddActivity() {
        ScheduleResult result = new ScheduleResult();

        Activity study = new Activity("Study", 10, 1, 0);

        result.addActivity(study);

        /*check that the activity was added to the list*/
        assertEquals(1, result.getSelectedActivities().size());
    }

}
