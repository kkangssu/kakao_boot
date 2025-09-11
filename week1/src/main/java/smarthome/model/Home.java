package smarthome.model;

public class Home {
    private double temperature;
    private double humidity;

    private static final double DEFAULT_TEMPERATURE = 31;
    private static final double DEFAULT_HUMIDITY = 41;

    // 기본 생성자
    public Home() {
        this.temperature = DEFAULT_TEMPERATURE;
        this.humidity = DEFAULT_HUMIDITY;
    }

    // getter, setter
    public double getTemperature() {
        return temperature;
    }
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
    public double getHumidity() {
        return humidity;
    }
    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public String getHomeStatus(){
        return String.format("현재 집 온도: %.1f 도 / 습도: %.1f %%", temperature, humidity);
    }
}
