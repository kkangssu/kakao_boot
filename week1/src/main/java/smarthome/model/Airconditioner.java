package smarthome.model;

public class Airconditioner implements SmartDevice{

    private boolean isOn;
    private boolean isConnected;
    private int targetTemperature;
    private int intensity;
    private int timer;

    private static final int DEFAULT_TEMPERATURE = 26;
    private static final int DEFAULT_INTENSITY = 2;
    private static final int DEFAULT_TIME = Integer.MAX_VALUE;
    private static final int MIN_TEMPERATURE = 16;
    private static final int MAX_TEMPERATURE = 30;
    private static final int MIN_INTENSITY = 1;
    private static final int MAX_INTENSITY = 5;

    // 기본 생성자
    public Airconditioner() {
        isOn = false;
        isConnected = true;
        this.targetTemperature = DEFAULT_TEMPERATURE;
        this.intensity = DEFAULT_INTENSITY;
        this.timer = DEFAULT_TIME;
    }

    // getter, setter
    public int getTargetTemperature() {
        return targetTemperature;
    }
    public boolean setTargetTemperature(int targetTemperature) {
        if(targetTemperature < MIN_TEMPERATURE || targetTemperature > MAX_TEMPERATURE) {
            return false;
        }
        this.targetTemperature = targetTemperature;
        return true;
    }
    public int getIntensity() {
        return intensity;
    }
    public boolean setIntensity(int intensity) {
        if(intensity < MIN_INTENSITY || intensity > MAX_INTENSITY) {
            return false;
        }
        this.intensity = intensity;
        return true;
    }
    public int getTimer() {
        return timer;
    }
    public boolean setTimer(int time) {
        if(time < 0 || time > Integer.MAX_VALUE) {
            return false;
        }
        this.timer = time;
        return true;
    }
    public boolean isConnected() {
        return isConnected;
    }
    public boolean isOn() {
        return isOn;
    }

    // SmartDevice 상속
    @Override
    public void connect() {
        if(isOn) {
            this.isConnected = true;
        }
    }

    @Override
    public void disconnect() {
        if(isOn) {
            this.isConnected = false;
        }
    }

    @Override
    public String getStatus(){
        if(!isOn) {
            return "OFF";
        }
        if(timer == DEFAULT_TIME) {
            return String.format("온도: %d 도 / 바람세기: %d", targetTemperature, intensity);
        }
        return String.format("온도: %d 도 / 바람세기: %d / %d 분 뒤 종료",  targetTemperature, intensity, timer);
    }

    // Device 상속
    @Override
    public void turnOn() {
        this.isOn = true;
    }

    @Override
    public void turnOff() {
        this.isOn = false;
    }

    public void decreaseTimer(){
        if(isOn && timer != DEFAULT_TIME && timer > 0) {
            timer--;
            if(timer == 0) turnOff();
        }
    }


}
