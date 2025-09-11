package smarthome.thread;

import smarthome.model.Airconditioner;
import smarthome.model.Home;
import smarthome.model.Humidifier;

public class EnvironmentThread extends Thread{

    private Home home;
    private Airconditioner airconditioner;
    private Humidifier humidifier;
    private boolean running = true;

    public EnvironmentThread(Home home, Airconditioner airconditioner, Humidifier humidifier){
        this.home = home;
        this.airconditioner = airconditioner;
        this.humidifier = humidifier;
    }

    @Override
    public void run(){
        while(running){
            updateEnvironment();

            try{
                // 1분마다 동작
                Thread.sleep(60000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }

    public void stopThread(){
        running = false;
    }

    private void updateEnvironment(){
        // 에어컨
        // 현재 집의 온도가 설정한 온도보다 높으면 세기에 따라 일정한 비율로 온도가 낮아지고, 습도가 낮아짐
        if(airconditioner.isOn() && (home.getTemperature() > airconditioner.getTargetTemperature())){
            double tempChange = 0.1 * airconditioner.getIntensity();
            double humidityChange = 0.1;

            home.setTemperature(home.getTemperature() -  tempChange);
            home.setHumidity(home.getHumidity() - humidityChange);
        }
        // 가습기
        // 현재 집의 습도가 설정한 습도보다 낮으면 세기에 따라 일정한 비율로 습도가 높아지고, 온도가 올라감
        if(humidifier.isOn() && (home.getHumidity() < humidifier.getTargetHumidity())){
            double humidityChange = 0.1 * humidifier.getIntensity();
            double tempChange = 0.05;

            home.setTemperature(home.getTemperature() + tempChange);
            home.setHumidity(home.getHumidity() + humidityChange);
        }
    }
}
