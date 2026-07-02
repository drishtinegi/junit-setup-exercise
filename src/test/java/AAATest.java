import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.ArrayList;
import java.util.List;

public class AAATest {
    private List<String> testList;

    @Before
    public void setUp() {
        // This runs BEFORE every @Test method
        System.out.println("Setting up test data...");
        testList = new ArrayList<>();
        testList.add("Initial Item");
    }

    @After
    public void tearDown() {
        // This runs AFTER every @Test method
        System.out.println("Tearing down and cleaning up...");
        testList.clear();
        testList = null;
    }

    @Test
    public void testAddItemUsingAAA() {

        String newItem = "New Item";
        int expectedSize = 2;

        testList.add(newItem);

        assertEquals(expectedSize, testList.size());
        assertEquals(newItem, testList.get(1));
    }

    @Test
    public void testRemoveItemUsingAAA() {

        int expectedSize = 0;
        testList.remove("Initial Item");
        assertEquals(expectedSize, testList.size());
    }
}