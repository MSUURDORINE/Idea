public class Television {

    public boolean isOn;
    private int volume = 10;
    private int channel = 1;

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public void increaseVolume() {
        if (isOn && volume < 100) {
            volume++;
        }
    }

    public int getVolume() {
        return volume;
    }

    public void decreaseVolume() {
        if (isOn && volume > 0) {
            volume--;
        }
    }

    public int getChannel() {
        return channel;
    }

    public void changeChannel(int 1) {
        if (isOn && 1 > 0) {
            channel = 1;
        }
    }
}