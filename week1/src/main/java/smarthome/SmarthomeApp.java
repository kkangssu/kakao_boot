package smarthome;

import smarthome.controller.MainMenuController;
import smarthome.model.Airconditioner;
import smarthome.model.Home;
import smarthome.model.Humidifier;
import smarthome.thread.DeviceTimerThread;
import smarthome.thread.EnvironmentThread;

public class SmarthomeApp {

    private Home home;
    private Airconditioner airconditioner;
    private Humidifier humidifier;
    private EnvironmentThread environmentThread;
    private DeviceTimerThread timerThread;

    public static void main(String[] args) {
        SmarthomeApp app = new SmarthomeApp();
        app.startSimulation();
    }

    public void startSimulation() {
        System.out.println("안녕하세요 스마트홈입니다!");

        // 객체 초기화
        home = new Home();
        airconditioner = new Airconditioner();
        humidifier = new Humidifier();

        // 스레드 시작
        environmentThread = new EnvironmentThread(home, airconditioner, humidifier);
        timerThread = new DeviceTimerThread(airconditioner, humidifier);

        environmentThread.start();
        timerThread.start();

        MainMenuController mainController = new MainMenuController(home, airconditioner, humidifier);
        mainController.run();

        stopThreads();
        System.out.println("스마트홈을 종료합니다.");
    }

    public void stopThreads() {
        try {
            environmentThread.stopThread();
            timerThread.stopThread();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
