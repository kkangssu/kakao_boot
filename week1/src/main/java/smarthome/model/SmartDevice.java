package smarthome.model;

// 스마트홈의 스마트기기 인터페이스

public interface SmartDevice extends Device {
    public abstract void connect();
    public abstract void disconnect();
}
