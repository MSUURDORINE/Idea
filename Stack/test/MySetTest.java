import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MySetTest {
    @Test
    void testThatSetIsEmpty() {
        MySet set = new MySet();
        assertTrue(set.isEmpty());
    }

    @Test
    void testThatSetIsNotEmptyAfterAdding() {
        MySet set = new MySet();
        set.add("Dorine");
        assertFalse(set.isEmpty());
    }

    @Test
    void testThatSetCanAddItem() {
        MySet set = new MySet();
        assertTrue(set.add("Dorine"));
    }

    @Test
    void testThatSetDoesNotAllowDuplicates() {
        MySet set = new MySet();
        set.add("Dorine");
        assertFalse(set.add("Dorine"));
    }


    @Test
    void testThatSetSizeIncreasesAfterAdding() {
        MySet set = new MySet();
        set.add("Dorine");
        set.add("John");
        assertEquals(2, set.size());
    }

    @Test
    void testThatSetContainsItem() {
        MySet set = new MySet();
        set.add("Dorine");
        assertTrue(set.contains("Dorine"));
    }

    @Test
    void testThatSetCanRemoveItem() {
        MySet set = new MySet();
        set.add("Dorine");
        assertTrue(set.remove("Dorine"));
        assertEquals(0, set.size());
    }


    @Test
    void testThatSetDoesNotContainMissingItem() {
        MySet set = new MySet();
        assertFalse(set.contains("John"));
    }

    @Test
    void testThatSetCanClearItems() {
        MySet set = new MySet();
        set.add("Dorine");
        set.add("John");
        set.clear();
        assertTrue(set.isEmpty());
    }

    @Test
    void testThatRemovingMissingItemReturnsFalse() {
        MySet set = new MySet();
        assertFalse(set.remove("Peter"));
    }
}