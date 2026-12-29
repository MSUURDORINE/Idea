import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyMapTest {

        private MyMap<String, Integer> map;

        @BeforeEach
        void setUp() {
            map = new MyMap<>();
        }

        @Test
      public void testThatShouldReturnZeroWhenMapIsEmpty() {
            assertEquals(0, map.size());
        }

        @Test
        public void testThatShouldReturnNumberOfKeyValuePairs() {
            map.put("A", 10);
            map.put("B", 20);

            assertEquals(2, map.size());
        }

        @Test
        public void testThatShouldNotIncreaseSizeWhenExistingKeyIsUpdated() {
            map.put("A", 10);
            map.put("A", 20);

            assertEquals(1, map.size());
        }

        @Test
        public void testThatShouldReturnTrueWhenMapIsEmpty() {
            assertTrue(map.isEmpty());
        }

        @Test
        public void testThatShouldReturnFalseWhenMapContainsEntries() {
            map.put("A", 10);

            assertFalse(map.isEmpty());
        }

        @Test
        public void testThatShouldReturnTrueAfterMapIsCleared() {
            map.put("A", 10);
            map.clear();

            assertEquals(true, map.isEmpty());
        }

        @Test
    public void testThatShouldReturnTrueWhenKeyExists() {
            map.put("name", 25);

            assertTrue(map.containsKey("name"));
        }

        @Test
    public void testThatShouldReturnFalseWhenKeyDoesNotExist() {
            assertFalse(map.containsKey("age"));
        }

        @Test
        public void testThatShouldRecognizeNullAsAKey() {
            map.put(null, 10);

            assertTrue(map.containsKey(null));
        }

        @Test
        public void testThatShouldReturnTrueWhenValueExists() {
            map.put("A", 10);

            assertTrue(map.containsValue(10));
        }

        @Test
        public void testThatShouldReturnFalseWhenValueDoesNotExist() {
            map.put("A", 10);

            assertFalse(map.containsValue(20));
        }

        @Test
        public void testThatShouldRecognizeNullAsAValue() {
            map.put("A", null);

            assertTrue(map.containsValue(null));
        }

        @Test
        public void testThatShouldReturnValueForExistingKey() {
            map.put("age", 20);

            assertEquals(20, map.get("age"));
        }
}
