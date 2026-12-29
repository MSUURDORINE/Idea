import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyStackTest {
    private MyStack myStack;

    @BeforeEach
    public void setUp() {
        myStack = new MyStack();
    }

    @Test
    public void testThatStack_isEmpty() {
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testThatICan_pushAndStack_isNotEmpty() {
        assertTrue(myStack.isEmpty());
        myStack.push("Dorine");
        assertFalse(myStack.isEmpty());
    }

    @Test
    public void testThatI_canPush_andPop_andStackIsEmpty() {
        assertTrue(myStack.isEmpty());
        myStack.push("Dorine");
        assertFalse(myStack.isEmpty());
        myStack.pop();
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testThatStack_throwsException_whenIPopEmptyStack() {
        assertTrue(myStack.isEmpty());
        assertThrows(IllegalArgumentException.class, () -> myStack.pop());
    }

    @Test
    public void testThatStack_willPopTheLast_elementPushed() {
        assertTrue(myStack.isEmpty());
        myStack.push("Dorine");
        myStack.push("msuur");
        assertFalse(myStack.isEmpty());

        assertEquals("msuur", myStack.pop());
        assertEquals("Dorine", myStack.pop());
    }

    @Test
    public void testThatIPush_threeElements_andISee_theLastOneAdded_whenIPeek() {
        assertTrue(myStack.isEmpty());
        myStack.push("Dorine");
        myStack.push("Msuur");
        myStack.push("Tyowase");

        assertEquals("Tyowase", myStack.peek());
    }

    @Test
    public void testThatI_pushThreeElements_popOne_andPeekToCheck_theLastOne() {
        assertTrue(myStack.isEmpty());
        myStack.push("Dorine");
        myStack.push("Msuur");
        myStack.push("Tyowase");
        myStack.pop();
        assertEquals("Msuur", myStack.peek());
    }

    @Test
    public void throwExceptionWhenI_peekAnEmptyStack() {
        assertTrue(myStack.isEmpty());
        assertThrows(IllegalArgumentException.class, () -> myStack.peek());
    }

    @Test
    public void testThat_searchForElementReturns_thePositionInStack() {
        assertTrue(myStack.isEmpty());
        myStack.push("Dorine");
        myStack.push("Msuur");
        myStack.push("Tyowase");

    }
    @Test
    public void testThat_searchForAnElement_returnsMinusOne_ifTheElementIsNotInStack() {
        assertTrue(myStack.isEmpty());
        myStack.push("Dorine");
        myStack.push("Msuur");

        assertEquals(-1, myStack.search("Tyowase"));
    }



}
