package smarthome.controller;

import smarthome.model.Airconditioner;

import java.util.Scanner;

/*
메인 메뉴에서 에어컨 설정을 선택한 경우 시작되는 에어컨 설정 컨트롤러 클래스
 */
public class AirconditionerController {

    private Airconditioner airconditioner;
    private Scanner scanner;

    public AirconditionerController(Airconditioner airconditioner, Scanner scanner) {
        this.airconditioner = airconditioner;
        this.scanner = scanner;
    }

    public void handleAirconditioner(){
        if(!airconditioner.isConnected()){
            System.out.println("에어컨이 연결되어 있지 않습니다.");
            return;
        }

        while(true){
            System.out.println("\n=== 에어컨 설정 ===");

            if(!airconditioner.isOn()){
                System.out.println("1. 에어컨 켜기");
                System.out.println("2. 뒤로가기");
                System.out.print("선택: ");

                int choice = scanner.nextInt();
                switch (choice){
                    case 1:
                        airconditioner.turnOn();
                        System.out.println("에어컨을 켰습니다.");
                        break;
                    case 2:
                        return; // 메인메뉴로 돌아가기
                    default:
                        System.out.println("다시 선택해 주세요.");
                }
            }
            else{
                System.out.println("1. 에어컨 끄기");
                System.out.println("2. 온도 설정");
                System.out.println("3. 바람 세기 설정");
                System.out.println("4. 타이머 설정");
                System.out.println("5. 에어컨 연결 해제");
                System.out.println("6. 뒤로가기");
                System.out.print("선택: ");

                int choice = scanner.nextInt();
                switch (choice){
                    case 1:
                        airconditioner.turnOff();
                        System.out.println("에어컨을 껐습니다.");
                        return;
                    case 2:
                        handleTemperature();
                        break;
                    case 3:
                        handleIntensity();
                        break;
                    case 4:
                        handleTimer();
                        break;
                    case 5:
                        airconditioner.disconnect();
                        return;
                    case 6:
                        return;
                    default:
                        System.out.println("다시 선택해 주세요.");
                }
            }
        }
    }

    public void handleConnect(){
        System.out.println("에어컨을 연결하시겠습니까?");
        System.out.println("1. 연결하기");
        System.out.println("2. 뒤로가기");
        System.out.print("선택: ");

        int choice = scanner.nextInt();
        if(choice == 1){
            airconditioner.connect();
            handleAirconditioner();
        }
        else if(choice != 2){
            System.out.println("다시 선택해 주세요.");
        }
    }

    private void handleTemperature(){
        while(true){
            System.out.print("에어컨 희망 온도를 입력하세요 (16-30도): ");
            int temperature = scanner.nextInt();

            if(airconditioner.setTargetTemperature(temperature)){
                System.out.println(temperature + "도로 설정했습니다.");
                break;
            }
            else{
                System.out.println("잘못된 온도 범위입니다. 다시 입력해주세요.");
            }
        }
    }

    private void handleIntensity(){
        while(true){
            System.out.print("에어컨 바람 세기를 입력하세요 (1-5): ");
            int intensity = scanner.nextInt();

            if(airconditioner.setIntensity(intensity)){
                System.out.println("바람 세기를 " + intensity + "로 설정했습니다.");
                break;
            }
            else{
                System.out.println("잘못된 바람세기 범위입니다. 다시 입력해주세요.");
            }
        }
    }

    private void handleTimer(){
        while(true){
            System.out.print("에어컨 타이머를 입력하세요 (분, 0은 해제): ");
            int time = scanner.nextInt();

            if(time == 0){
                airconditioner.setTimer(Integer.MAX_VALUE);
                System.out.println("타이머를 해제했습니다.");
                break;
            }
            else if(airconditioner.setTimer(time)){
                System.out.println("에어컨이 " + time + "분 뒤 꺼집니다.");
                break;
            }
            else{
                System.out.println("잘목된 타이머 시간입니다. 다시 입력해주세요.");
            }
        }
    }

}
