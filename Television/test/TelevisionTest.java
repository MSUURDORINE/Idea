import org.junit.Test;

import static org.junit.Assert.*;

public class TelevisionTest {

    @Test
    public void testThatTVTurnOff() {
        Television television = new Television();

        television.turnOn();
        television.turnOff();

        assertFalse(television.isOn);
    }

    @Test
    public void testThatICanIncreaseVolume() {
        Television television = new Television();

        television.turnOn();

        int initialVolume = television.getVolume();
        television.increaseVolume();

        assertEquals(initialVolume + 1, television.getVolume());
    }

    @Test
    public void testThatICanDecreaseVolume() {
        Television television = new Television();

        television.turnOn();
        television.increaseVolume();
        television.increaseVolume();

        int initialVolume = television.getVolume();
        television.decreaseVolume();

        assertEquals(initialVolume - 1, television.getVolume());
    }

    @Test
    public void testThatICanChangeChannel() {
        Television television = new Television();

        television.turnOn();

        television.changeChannel(5);

        assertEquals(5, television.getChannel());
    }

    @Test
    public void testThatInvalidChannel() {
        Television television = new Television();

        television.turnOn();

        int initialChannel = television.getChannel();
        television.changeChannel(150);

        assertEquals(initialChannel, television.getChannel());
    }
}