import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayListTest {

    ArrayList myArrayList;

    @BeforeEach
    public void setUp() {
        myArrayList = new ArrayList(10);
    }

    @Test
    public void testThatWhenArrayListIsCreatedEmpty() {
        assertTrue(myArrayList.isEmpty());
    }

    @Test
    public void testThatIfIAddAnElementIntoAnEmptyArrayList() {
        assertTrue(myArrayList.isEmpty());

        myArrayList.add("Dorine");

        assertEquals(1, myArrayList.size());
    }
}