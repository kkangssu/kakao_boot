package smarthome.controller;

import smarthome.model.Airconditioner;
import smarthome.model.Home;
import smarthome.model.Humidifier;

import java.util.Scanner;

public class MainMenuController {

    private Home home;
    private Airconditioner airconditioner;
    private Humidifier humidifier;
    private Scanner scanner;
    private AirconditionerController airconditionerController;
    private HumidifierController humidifierController;

    public MainMenuController(Home home, Airconditioner airconditioner, Humidifier humidifier) {
        this.home = home;
        this.airconditioner = airconditioner;
        this.humidifier = humidifier;
        this.scanner = new Scanner(System.in);

        this.airconditionerController = new AirconditionerController(airconditioner, scanner);
        this.humidifierController = new HumidifierController(humidifier, scanner);
    }

    public void run(){

        boolean running = true;

        while(running){
            displayStatus();
            displayMainMenu();

            int choice = scanner.nextInt();

            switch (choice){
                case 1:
                    if(airconditioner.isConnected()){
                        airconditionerController.handleAirconditioner();
                    }
                    else{
                        airconditionerController.handleConnect();
                    }
                    break;
                case 2:
                    if(humidifier.isConnected()){
                        humidifierController.handleHumidifier();
                    }
                    else{
                        humidifierController.handleConnect();
                    }
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("다시 선택해주세요.");
            }
        }
    }

    // 현재 집 상태
    public void displayStatus(){
        System.out.println("\n======================================");
        System.out.println(home.getHomeStatus());
        System.out.println("—————————————————————————");

        if (airconditioner.isConnected()) {
            System.out.println("에어컨");
            System.out.println(airconditioner.getStatus());
        }

        if (humidifier.isConnected()) {
            System.out.println("가습기");
            System.out.println(humidifier.getStatus());
        }

        System.out.println("======================================");
    }

    // 메인 메뉴
    public void displayMainMenu(){
        System.out.println("\n메뉴를 선택하세요:");
        System.out.println("1. 에어컨 제어");
        System.out.println("2. 가습기 제어");
        System.out.println("3. 종료");
        System.out.print("선택: ");
    }
}
