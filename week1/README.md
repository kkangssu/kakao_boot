## 집 환경 제어 및 모니터링 시뮬레이터

### 프로그램 클래스 설계도(다이어그램)
<img width="500" height="717" alt="클래스다이어그램5" src="https://github.com/user-attachments/assets/f4ddb5df-94c0-4cc9-a188-de1c53097b92" />

1. `Device 인터페이스` ← SmartDevice 인터페이스
    - device의 전원을 끄고 킬 수 있다 → turnOn(), turnOff()
2. `SmartDevice 인터페이스` ← Airconditioner 클래스, Humidifier 클래스
    - SmartDevice는 네트워크에 연결하고 끊을 수 있다 → connect(), disconnect()
    - SmartDevice는 기기의 상태를 표시할 수 있다. → getStatus()
3. `Airconditioner 클래스`
    - 사용자가 에어컨을 키면 에어컨은 기본 온도, 기본 바람세기로 설정되어 있다
    - 사용자는 에어컨으로 원하는 집 온도를 CLI에서 입력해 설정할 수 있다
    - 사용자는 원하는 에어컨 바람 세기를 CLI에서 입력해 설정할 수 있다
    - 사용자는 에어컨이 틀어져있기를 바라는 시간을 CLI에서 입력해 설정할 수 있다
    - 타이머는 1분마다 1분씩 감소한다 → decreaseTimer()
4. `Humidifier 클래스`
    - 사용자가 가습기를 키면 가습기는 기본 습도, 기본 세기로 설정되어 있다
    - 사용자는 가습기로 원하는 집의 습도를 CLI에서 입력해 설정할 수 있다
    - 사용자는 원하는 가습기 세기를 CLI에서 입력해 설정할 수 있다
    - 가습기의 물이 다 사용되면 가습기를 켤 수 없다 이때 가습기 물을 채워야 한다 → refillWater()
    - 가습기를 켜면 세기에 비례해 물이 사용된다 → consumeWater()
    - 타이머는 1분마다 1분씩 감소한다 → decreaseTimer()
5. `Home 클래스`
    - 집의 온도와 습도

### 동작
<img width="406" height="928" alt="스크린샷 2025-09-11 오후 8 48 23" src="https://github.com/user-attachments/assets/9745c6e0-1954-4fa0-90a8-9ae0a8cfd0da" />

<img width="404" height="992" alt="스크린샷 2025-09-11 오후 8 49 17" src="https://github.com/user-attachments/assets/b15ef415-28ef-4839-9b56-72f21e5d22d2" />

