package smarthome.controller;

import smarthome.model.Humidifier;

import java.util.Scanner;

public class HumidifierController {

    private Humidifier humidifier;
    private Scanner scanner;

    public HumidifierController(Humidifier humidifier, Scanner scanner) {
        this.humidifier = humidifier;
        this.scanner = scanner;
    }

    public void handleHumidifier(){
        if(!humidifier.isConnected()){
            System.out.println("가습기가 연결되어 있지 않습니다.");
            return;
        }

        while(true){
            System.out.println("\n=== 가습기 설정 ===");

            if(!humidifier.isOn()){
                System.out.println("1. 가습기 켜기");
                System.out.println("2. 가습기 물 채우기");
                System.out.println("3. 뒤로가기");
                System.out.print("선택: ");

                int choice = scanner.nextInt();
                switch (choice){
                    case 1:
                        if(humidifier.hasEnoughWater()){
                            humidifier.turnOn();
                            System.out.println("가습기를 켰습니다.");
                        }
                        else{
                            System.out.println("가습기 물이 부족합니다. 물을 채워주세요.");
                        }
                        break;
                    case 2:
                        humidifier.refillWater();
                        System.out.println("가습기 물을 채웠습니다.");
                        break;
                    case 3:
                        return; // 메인메뉴로 돌아가기
                    default:
                        System.out.println("다시 선택해 주세요.");
                }
            }
            else{
                System.out.println("1. 가습기 끄기");
                System.out.println("2. 습도 설정");
                System.out.println("3. 세기 설정");
                System.out.println("4. 타이머 설정");
                System.out.println("5. 가습기 물 채우기");
                System.out.println("6. 가습기 연결 해제");
                System.out.println("7. 뒤로가기");
                System.out.print("선택: ");

                int choice = scanner.nextInt();
                switch (choice){
                    case 1:
                        humidifier.turnOff();
                        System.out.println("가습기를 껐습니다.");
                        return;
                    case 2:
                        handleHumidity();
                        break;
                    case 3:
                        handleIntensity();
                        break;
                    case 4:
                        handleTimer();
                        break;
                    case 5:
                        humidifier.refillWater();
                        System.out.println("가습기 물을 채웠습니다.");
                        break;
                    case 6:
                        humidifier.disconnect();
                        return;
                    case 7:
                        return;
                    default:
                        System.out.println("다시 선택해 주세요.");
                }
            }
        }
    }

    public void handleConnect(){
        System.out.println("가습기를 연결하시겠습니까?");
        System.out.println("1. 연결하기");
        System.out.println("2. 뒤로가기");
        System.out.print("선택: ");

        int choice = scanner.nextInt();
        if(choice == 1){
            humidifier.connect();
            handleHumidifier();
        }
        else if(choice != 2){
            System.out.println("다시 선택해 주세요.");
        }
    }

    private void handleHumidity(){
        while (true){
            System.out.print("가습기 희망 습도를 입력하세요. (10-90%): ");
            int humidity = scanner.nextInt();

            if(humidifier.setTargetHumidity(humidity)){
                System.out.println(humidity + "%로 설정했습니다.");
                break;
            }
            else{
                System.out.println("잘못된 습도 범위입니다. 다시 입력해주세요.");
            }
        }
    }

    private void handleIntensity(){
        while(true){
            System.out.print("가습기 세기를 입력하세요 (1-5): ");
            int intensity = scanner.nextInt();

            if(humidifier.setIntensity(intensity)){
                System.out.println("가습기 세기를 " + intensity + "로 설정했습니다.");
                break;
            }
            else{
                System.out.println("잘못된 범위입니다. 다시 입력해주세요.");
            }
        }
    }

    private void handleTimer(){
        while(true){
            System.out.print("가습기 타이머를 입력하세요 (분, 0은 해제): ");
            int time = scanner.nextInt();

            if(time == 0){
                humidifier.setTimer(Integer.MAX_VALUE);
                System.out.println("타이머를 해제했습니다.");
                break;
            }
            else if(humidifier.setTimer(time)){
                System.out.println("가습기가 " + time + "분 뒤 꺼집니다.");
                break;
            }
            else{
                System.out.println("잘못된 타이머 시간입니다. 다시 입력해주세요.");
            }
        }
    }
}
