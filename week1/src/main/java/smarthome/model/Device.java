package smarthome.model;

// 스마트홈 기기의 최상위 인터페이스
// 일반 모든 기기

public interface Device {
    public abstract void turnOn();
    public abstract void turnOff();
}
