import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {

    @Test
    public void testThatBikeIs_OffWhenCreated(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());
    }

    @Test
    public void testThatBikeCanBeSwitchedOn_whenOff(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());
    }

    @Test
    public void testThatBikeCanPowerOff_whenSwitchedOn(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());

        bike.powerOff();
        assertFalse(bike.getPower());
    }

    @Test
    public void testThatBikeInitialSpeedIs_zero_whenCreated(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());

        assertEquals(0, bike.getSpeed());
    }

    @Test
    public void testThatBikeInitialGearValueIs_Zero(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());

        assertEquals(1, bike.getGear());
    }

    @Test
    public void testThatBikeBikeSpeedIncreasedBy_One_whenAcceleratingInGearOne(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());

        assertEquals(1, bike.getGear());

        assertEquals(0, bike.getSpeed());

        bike.accelerate();
        assertEquals(1, bike.getSpeed());
    }

    @Test
    public void testThatBikeGearCanBeChangedFrom_OneToTwo(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());

        assertEquals(1, bike.getGear());

        bike.changeGearForward();
        assertEquals(2, bike.getGear());
    }

    @Test
    public void testThatBikeCanAccelerateByTheValueOfTheCurrentGear(){
        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());

        assertEquals(1, bike.getGear());

        assertEquals(0, bike.getSpeed());

        for(int i= 1 ; i <= 5; i++){
            bike.accelerate();
        }

        assertEquals(5, bike.getSpeed());

        bike.changeGearForward();
        assertEquals(2, bike.getGear());

        bike.accelerate();
        assertEquals(7, bike.getSpeed());
    }

    @Test
    public void testThatBikeCanSwitchGearAutomaticallyWhenGearSpeedLimitIsReached(){

        Bike bike = new Bike();
        assertFalse(bike.getPower());

        bike.powerOn();
        assertTrue(bike.getPower());

        assertEquals(1, bike.getGear());

        assertEquals(0, bike.getSpeed());

        for(int i= 1 ; i <= 22; i++){
            bike.accelerate();
        }

        assertEquals(2, bike.getGear());
        assertEquals(24, bike.getSpeed());
    }
}