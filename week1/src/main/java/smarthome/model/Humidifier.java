package smarthome.model;

public class Humidifier implements SmartDevice{

    private boolean isOn;
    private boolean isConnected;
    private int targetHumidity;
    private int intensity;
    private int timer;
    private double waterLevel;

    private static final int DEFAULT_HUMIDITY = 50;
    private static final int DEFAULT_INTENSITY = 2;
    private static final int DEFAULT_WATER_LEVEL = 100;
    private static final int DEFAULT_TIME = Integer.MAX_VALUE;
    private static final int MIN_HUMIDITY = 10;
    private static final int MAX_HUMIDITY = 90;
    private static final int MIN_INTENSITY = 1;
    private static final int MAX_INTENSITY = 5;

    // 기본 생성자
    public Humidifier() {
        isOn = false;
        isConnected = true;
        targetHumidity = DEFAULT_HUMIDITY;
        intensity = DEFAULT_INTENSITY;
        timer = DEFAULT_TIME;
        waterLevel = DEFAULT_WATER_LEVEL;
    }

    // getter, setter
    public int  getTargetHumidity() {
        return targetHumidity;
    }
    public boolean setTargetHumidity(int targetHumidity) {
        if(targetHumidity < MIN_HUMIDITY || targetHumidity > MAX_HUMIDITY) {
            return false;
        }
        this.targetHumidity = targetHumidity;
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
        if(time < 0 || time > DEFAULT_TIME) {
            return false;
        }
        this.timer = time;
        return true;
    }
    public double getWaterLevel() {
        return waterLevel;
    }

    public boolean hasEnoughWater() {
        if(waterLevel > 0) return true;
        return false;
    }
    public void refillWater(){
        this.waterLevel = DEFAULT_WATER_LEVEL;
    }
    public boolean isConnected() {
        return isConnected;
    }
    public boolean isOn() {
        return isOn;
    }
    public void consumeWater() {
        if(isOn && waterLevel > 0) {
            waterLevel = waterLevel - 0.1*intensity;
            if(waterLevel <= 0) {
                waterLevel = 0;
                turnOff();
            }
        }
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
            return String.format("습도: %d %% / 세기: %d / 남은 물 양: %.1f", targetHumidity, intensity, waterLevel);
        }
        return String.format("습도: %d %% / 세기: %d / 남은 물 양: %.1f / %d 분 뒤 종료",  targetHumidity, intensity, waterLevel, timer);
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