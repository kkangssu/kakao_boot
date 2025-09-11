package smarthome.thread;

import smarthome.model.Airconditioner;
import smarthome.model.Humidifier;

public class DeviceTimerThread extends Thread{

    private Airconditioner airConditioner;
    private Humidifier humidifier;
    private boolean running = true;

    public DeviceTimerThread(Airconditioner airConditioner, Humidifier humidifier) {
        this.airConditioner = airConditioner;
        this.humidifier = humidifier;
    }

    // 타이머가 끝나거나 물을 다 사용하면 에어컨과 가습기 클래스의 메서드 내부에서 turnOff()가 실행되므로
    // 스레드에서 따로 isOn()을 체크하지 않음
    @Override
    public void run() {
        while (running) {
            // 타이머 시간 감소
            airConditioner.decreaseTimer();
            humidifier.decreaseTimer();

            // 가습기 물 소비
            humidifier.consumeWater();

            try {
                // 1분마다 동작
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void stopThread() {
        running = false;
    }
}
