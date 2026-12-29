public class Bike {

    private boolean power;
    private int speed;
    private int gear = 1;


    public boolean getPower() {
        return power;
    }

    public void powerOn() {
        power = true;
    }

    public void powerOff() {
        power = false;
    }

    public int getSpeed() {
        return speed;
    }

    public int getGear() {
        return gear;
    }

    public void accelerate() {

        if(speed > 19  && speed <= 30) {
            if(gear == 1)changeGearForward();
            speed +=gear;
        }
        else if(speed > 29 && speed <=40){
            if(gear == 2)changeGearForward();
            speed +=gear;
        }
        else if(speed > 40 ){
            if(gear == 3)changeGearForward();
            speed +=gear;
        }
        else {
            speed +=gear;
        }
    }

    public void changeGearForward() {
        gear++;
    }


}