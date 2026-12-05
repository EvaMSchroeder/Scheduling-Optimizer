package scheduleOptimizer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class StateTest {
    @Test
    public void testEquals() {
        State s1 = new State(0, 5, 3, new int[]{1, 2});
        State s2 = new State(0, 5, 3, new int[]{1, 2});
        /*states should be evaluated as equal*/
        assertEquals(s1, s2);
    }
    @Test
    public void testNotEquals() {
        State s1 = new State(0, 5, 3, new int[]{1, 2});
        State s2 = new State(1, 5, 3, new int[]{1, 2});
        /*states should be evaluated as not equal, as they are at different days*/
        assertNotEquals(s1, s2);
    }
    @Test
    public void testHashCode() {
        State s1 = new State(0, 5, 3, new int[]{1, 2});
        State s2 = new State(0, 5, 3, new int[]{1, 2});
        /*should have the same hash code as both states represent the same state*/
        assertEquals(s1.hashCode(), s2.hashCode());
    }


}
