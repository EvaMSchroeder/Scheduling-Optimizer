package scheduleOptimizer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ActivityTest {
    @Test
    public void testActivityConstructor() {
        Activity activity =
                new Activity("Study", 10, 1, 2);

        assertEquals("Study", activity.getName());
        assertEquals(10, activity.getValue());
        assertEquals(1, activity.getEnergyRequired());
        assertEquals(2, activity.getMinHours());
    }
}
