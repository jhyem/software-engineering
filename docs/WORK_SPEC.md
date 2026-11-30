# Smart Parking Management System - 작업 명세서

## 1. 프로젝트 개요

JavaFX 기반 무인 주차 관리 시스템을 개발한다. 차량 입차, 주차 공간 배정, 출입 통제, 요금 정산, 결제 및 차량 위치 조회까지의 전체 주차 관리 프로세스를 구현한다.

실제 하드웨어 및 외부 결제 시스템은 연결하지 않으며, JavaFX UI와 Java 객체 지향 프로그래밍을 활용하여 시뮬레이션 형태로 구현한다.

## 2. 기술 스택

| 구분 | 기술 |
|---|---|
| Language | Java |
| GUI Framework | JavaFX |
| UI Layout | FXML |
| UI Design | Scene Builder |
| Data Storage | ArrayList<T> |
| Programming Paradigm | OOP |
| IDE | IntelliJ IDEA / Eclipse |
| Version Control | Git / GitHub |

## 3. 팀 구성 및 역할 분담

| 담당자 | 담당 영역 | 주요 구현 기능 |
|---|---|---|
| 조동진 (Developer A) | 출입 통제 및 주차 공간 관리 | 차량 등록, 입출차, 주차 공간 배정, 차단기 제어 |
| 정혜민 (Developer B) | 요금 정산 및 차량 위치 안내 | 요금 계산, 결제 처리, 차량 위치 조회 |
| 공통 | 시스템 통합 | 데이터 모델 설계, UI 연동, 통합 테스트 |

## 4. 시스템 아키텍처

```text
JavaFX UI / FXML
       |
       v
Controller Layer
       |
       v
Service Layer
       |
       v
Model / Data Store
       |
       v
ArrayList<T>
```

- **View**: FXML 기반 사용자 인터페이스
- **Controller**: 사용자 입력 및 UI 이벤트 처리
- **Service**: 입출차, 주차 공간 관리, 요금 계산 및 결제 로직
- **Model**: 차량 기록, 주차 공간 및 결제 정보 관리
- **Data Store**: 공통 ArrayList 컬렉션 관리

## 5. 공통 데이터 모델 설계

### 5.1 ParkingSlot

개별 주차 공간의 정보 및 점유 상태를 관리한다.

| Instance Variable | Type | Description |
|---|---|---|
| slotId | String | 주차 면 번호 |
| zone | String | 주차 구역 |
| isOccupied | boolean | 주차 공간 점유 여부 |

### 5.2 ParkingRecord

차량별 입차 및 출차 정보를 관리한다.

| Instance Variable | Type | Description |
|---|---|---|
| recordId | String | 주차 기록 고유 ID |
| vehicleNumber | String | 차량 번호 |
| entryTime | LocalDateTime | 입차 시각 |
| exitTime | LocalDateTime | 실제 출차 시각 |
| slotId | String | 배정된 주차 면 번호 |
| isPaid | boolean | 결제 완료 여부 |

### 5.3 Payment

차량별 결제 정보를 관리한다.

| Instance Variable | Type | Description |
|---|---|---|
| paymentId | String | 결제 고유 ID |
| recordId | String | 주차 기록 ID |
| vehicleNumber | String | 차량 번호 |
| amount | int | 결제 금액 |
| paymentMethod | String | 결제 수단 |
| paymentTime | LocalDateTime | 결제 시각 |

### 5.4 공통 데이터 저장소

```java
ArrayList<ParkingSlot> slotList;
ArrayList<ParkingRecord> recordList;
ArrayList<Payment> paymentList;
```

모든 서비스 클래스는 동일한 데이터 저장소를 공유한다. 각 서비스에서 별도의 컬렉션을 생성하여 데이터가 불일치하는 상황을 방지한다.

## 6. Developer A - 조동진

### A-01. 주차 공간 관리

**담당 클래스:** `ParkingSlot`, `ParkingSlotService`

- [ ] 주차 공간 객체 생성
- [ ] 주차 구역 및 주차 면 번호 초기화
- [ ] 전체 주차 공간 ArrayList 생성
- [ ] 빈 주차 공간 검색
- [ ] 입차 차량에 주차 공간 배정
- [ ] 주차 공간 점유 상태 변경
- [ ] 출차 시 주차 공간 점유 해제

**완료 조건**

- 이미 점유된 공간에는 차량을 배정하지 않는다.
- 빈 주차 공간이 없는 경우 입차를 거부한다.
- 출차가 완료되면 해당 공간을 다시 사용할 수 있다.

### A-02. 차량 입출차 관리

**담당 클래스:** `ParkingRecord`, `ParkingService`

- [ ] 차량 번호 입력 및 유효성 검사
- [ ] 중복 입차 여부 확인
- [ ] 입차 시각 기록
- [ ] ParkingRecord 객체 생성
- [ ] recordList에 차량 정보 등록
- [ ] 현재 주차 중인 차량 검색
- [ ] 결제 완료 여부 확인
- [ ] 출차 시각 기록
- [ ] 미등록 차량 및 미결제 차량 출차 방지

**완료 조건**

- 동일 차량이 동시에 두 개 이상의 주차 공간을 점유하지 않는다.
- 결제가 완료된 차량만 출차할 수 있다.
- 과거 입출차 기록은 프로그램 실행 중 유지한다.

### A-03. 번호판 인식 시뮬레이션

**담당 클래스:** `EntryController`

- [ ] 차량 번호 입력 TextField 구현
- [ ] 카메라 인식 Button 구현
- [ ] 차량 번호 검증 이벤트 연결
- [ ] 입차 서비스 호출
- [ ] 입차 승인 및 거부 메시지 출력
- [ ] 배정된 주차 위치 출력

**완료 조건**

- 카메라 인식 버튼을 클릭하면 입력된 차량 번호를 검증한다.
- 정상적인 차량 번호에 대해서만 입차 절차를 진행한다.
- 실제 카메라 및 OCR은 사용하지 않는다.

### A-04. 차단기 제어 시뮬레이션

**담당 클래스:** `GateService`

- [ ] 차단기 초기 상태 CLOSED 설정
- [ ] 입차 승인 시 OPEN 상태로 변경
- [ ] 출차 승인 시 OPEN 상태로 변경
- [ ] 일정 시간 경과 후 CLOSED 상태로 변경
- [ ] JavaFX Label 또는 ImageView를 통한 상태 표시
- [ ] 입출차 거부 시 CLOSED 상태 유지

**완료 조건**

- 입출차가 승인된 경우에만 차단기가 열린다.
- 차단기 작동 중에도 JavaFX UI가 멈추지 않는다.

### A-05. 잔여 주차 공간 안내

**담당 클래스:** `DashboardController`, `ParkingSlotService`

- [ ] 전체 주차 공간 개수 계산
- [ ] 점유 중인 주차 공간 개수 계산
- [ ] 잔여 주차 공간 개수 계산
- [ ] 주차 공간별 상태 시각화
- [ ] 입차 및 출차 이후 대시보드 갱신

**완료 조건**

- 실제 slotList의 점유 상태와 UI 표시 정보가 일치한다.
- 입차 시 잔여 공간이 감소하고 출차 시 증가한다.

## 7. Developer B - 정혜민

### B-01. 주차 요금 산정

**담당 클래스:** `FeeService`

- [ ] 차량 번호를 통한 주차 기록 검색
- [ ] 입차 시각 조회
- [ ] 정산 기준 시각 확인
- [ ] 전체 주차 시간 계산
- [ ] 기본 주차 요금 적용
- [ ] 초과 주차 시간 계산
- [ ] 추가 주차 요금 계산
- [ ] 최종 주차 요금 반환
- [ ] 잘못된 시간 정보 예외 처리

**완료 조건**

- 동일한 입차 시각, 정산 시각 및 요금 정책에 대해 동일한 요금이 산출된다.
- 주차 요금이 음수가 되지 않는다.
- 기본 시간 및 초과 시간에 대한 요금 계산이 정상적으로 수행된다.

### B-02. 무인 정산 및 결제

**담당 클래스:** `Payment`, `PaymentService`, `PaymentController`

- [ ] 차량 번호 입력 및 주차 기록 조회
- [ ] FeeService를 통한 요금 계산
- [ ] 차량 번호 및 주차 시간 출력
- [ ] 최종 결제 금액 출력
- [ ] 현금 결제 버튼 구현
- [ ] 카드 결제 버튼 구현
- [ ] Payment 객체 생성
- [ ] paymentList에 결제 정보 저장
- [ ] ParkingRecord의 isPaid 상태 변경
- [ ] 중복 결제 방지
- [ ] 결제 완료 메시지 출력

**완료 조건**

- 결제가 완료되면 해당 주차 기록의 isPaid 값이 true로 변경된다.
- 동일한 주차 기록에 대한 중복 결제를 방지한다.
- Developer A의 출차 서비스와 정상적으로 연동된다.
- 실제 금융 결제 시스템은 사용하지 않는다.

### B-03. 차량 위치 조회

**담당 클래스:** `LocationService`, `LocationController`

- [ ] 차량 번호 검색 UI 구현
- [ ] recordList에서 현재 주차 중인 차량 검색
- [ ] 차량에 배정된 slotId 확인
- [ ] slotList에서 해당 주차 공간 검색
- [ ] 주차 구역 출력
- [ ] 주차 면 번호 출력
- [ ] 현재 주차 상태 출력
- [ ] 미등록 차량 예외 처리
- [ ] 출차 완료 차량 예외 처리

**완료 조건**

- 현재 주차 중인 차량의 정확한 주차 위치를 반환한다.
- 이미 출차한 차량은 현재 주차 위치 조회 결과에 포함하지 않는다.

## 8. 공통 서비스 인터페이스

개발자 간 기능 연동을 위해 아래 메서드의 이름, 매개변수 및 반환 타입을 개발 초기에 확정한다.

| Class | Method | Return Type |
|---|---|---|
| ParkingSlotService | findAvailableSlot() | ParkingSlot |
| ParkingSlotService | getAvailableCount() | int |
| ParkingSlotService | getTotalCount() | int |
| ParkingSlotService | releaseSlot(String slotId) | void |
| ParkingService | enterVehicle(String vehicleNumber) | ParkingRecord |
| ParkingService | exitVehicle(String vehicleNumber) | boolean |
| ParkingService | findActiveRecord(String vehicleNumber) | ParkingRecord |
| FeeService | calculateFee(ParkingRecord record, LocalDateTime settlementTime) | int |
| PaymentService | processPayment(String recordId, String paymentMethod) | Payment |
| LocationService | findVehicleLocation(String vehicleNumber) | ParkingSlot |
| GateService | openGate() | void |
| GateService | closeGate() | void |

검색 실패 시 반환 방식 및 예외 처리 방식은 공통으로 정의한다.

## 9. 사용자 인터페이스 구현

| ID | 화면 | FXML | 담당 |
|---|---|---|---|
| UI-01 | 메인 대시보드 | dashboard.fxml | A |
| UI-02 | 차량 입차 화면 | entry.fxml | A |
| UI-03 | 주차 공간 현황 | parking-status.fxml | A |
| UI-04 | 요금 정산 화면 | settlement.fxml | B |
| UI-05 | 결제 화면 | payment.fxml | B |
| UI-06 | 차량 위치 조회 화면 | location.fxml | B |
| UI-07 | 차량 출차 화면 | exit.fxml | A |

- [ ] FXML 화면 설계
- [ ] Scene Builder를 활용한 UI 구성
- [ ] Controller와 FXML 연결
- [ ] 버튼 이벤트 연결
- [ ] 화면 전환 기능 구현
- [ ] 오류 및 성공 메시지 출력
- [ ] 전체 UI 디자인 통일

## 10. 프로젝트 디렉터리 구조

```text
smart-parking-system/
├── README.md
├── WORK_SPEC.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/
    │   │   └── parking/
    │   │       ├── Main.java
    │   │       ├── model/
    │   │       │   ├── ParkingSlot.java
    │   │       │   ├── ParkingRecord.java
    │   │       │   └── Payment.java
    │   │       ├── repository/
    │   │       │   └── ParkingDataStore.java
    │   │       ├── service/
    │   │       │   ├── ParkingService.java
    │   │       │   ├── ParkingSlotService.java
    │   │       │   ├── GateService.java
    │   │       │   ├── FeeService.java
    │   │       │   ├── PaymentService.java
    │   │       │   └── LocationService.java
    │   │       └── controller/
    │   │           ├── DashboardController.java
    │   │           ├── EntryController.java
    │   │           ├── ParkingStatusController.java
    │   │           ├── SettlementController.java
    │   │           ├── PaymentController.java
    │   │           ├── LocationController.java
    │   │           └── ExitController.java
    │   └── resources/
    │       ├── fxml/
    │       ├── css/
    │       └── images/
    └── test/
        └── java/
```

## 11. 시스템 동작 프로세스

### 11.1 입차 프로세스

```mermaid
flowchart TD
    A[차량 번호 입력] --> B{차량 번호 유효성 검사}
    B -->|실패| X[입차 거부]
    B -->|성공| C{중복 입차 여부}
    C -->|중복| X
    C -->|정상| D{빈 주차 공간 존재}
    D -->|없음| X
    D -->|있음| E[주차 공간 배정]
    E --> F[입차 기록 생성]
    F --> G[주차 공간 점유 처리]
    G --> H[차단기 개방]
    H --> I[대시보드 갱신]
```

### 11.2 정산 및 출차 프로세스

```mermaid
flowchart TD
    A[차량 번호 입력] --> B{주차 기록 존재}
    B -->|없음| X[처리 거부]
    B -->|있음| C[주차 요금 계산]
    C --> D[결제 수단 선택]
    D --> E{결제 완료}
    E -->|실패| F[미결제 상태 유지]
    E -->|성공| G[결제 기록 저장]
    G --> H[정산 상태 변경]
    H --> I[출차 요청]
    I --> J{결제 상태 확인}
    J -->|미결제| X
    J -->|결제 완료| K[출차 시각 기록]
    K --> L[주차 공간 점유 해제]
    L --> M[차단기 개방]
    M --> N[대시보드 갱신]
```

## 12. 개발 단계 및 마일스톤

| 단계 | 작업 내용 | 담당 | 상태 |
|---|---|---|---|
| Phase 1 | 개발 환경 설정 및 GitHub 저장소 구성 | 공통 | TODO |
| Phase 2 | 공통 데이터 모델 및 인터페이스 설계 | 공통 | TODO |
| Phase 3 | 차량 입출차 및 주차 공간 관리 구현 | A | TODO |
| Phase 4 | 요금 계산 및 결제 기능 구현 | B | TODO |
| Phase 5 | 차단기 및 잔여 공간 안내 구현 | A | TODO |
| Phase 6 | 차량 위치 조회 기능 구현 | B | TODO |
| Phase 7 | JavaFX UI 및 서비스 연동 | 공통 | TODO |
| Phase 8 | 시스템 통합 및 예외 처리 | 공통 | TODO |
| Phase 9 | 최종 테스트 및 문서 작성 | 공통 | TODO |

Phase 3~6은 공통 데이터 모델 및 인터페이스 확정 이후 병렬 개발할 수 있다.

## 13. GitHub 협업 규칙

### 13.1 Branch 전략

```text
main
└── develop
    ├── feature/common-model
    ├── feature/parking-slot
    ├── feature/vehicle-entry
    ├── feature/vehicle-exit
    ├── feature/gate-control
    ├── feature/dashboard
    ├── feature/fee-calculation
    ├── feature/payment
    └── feature/vehicle-location
```

| Branch | 용도 |
|---|---|
| main | 최종 완성 코드 |
| develop | 개발 기능 통합 |
| feature/* | 개별 기능 개발 |

### 13.2 Commit Message 규칙

```text
feat: 새로운 기능 추가
fix: 오류 수정
refactor: 코드 구조 개선
docs: 문서 수정
style: 코드 스타일 수정
test: 테스트 코드 추가
chore: 개발 환경 및 설정 변경
```

예시:

```text
feat: implement parking slot allocation
feat: implement parking fee calculation
fix: prevent duplicate vehicle entry
docs: update work specification
```

### 13.3 Pull Request 규칙

- [ ] 작업 단위별 feature 브랜치 생성
- [ ] 담당 기능 구현 및 자체 테스트
- [ ] develop 브랜치로 Pull Request 생성
- [ ] 팀원 코드 리뷰 진행
- [ ] 충돌 및 오류 해결
- [ ] develop 브랜치에 병합
- [ ] 최종 통합 테스트 이후 main에 병합

## 14. 테스트 명세서

| ID | 테스트 항목 | 예상 결과 | 완료 |
|---|---|---|---|
| TC-01 | 정상 차량 입차 | 주차 공간 배정 및 기록 생성 | TODO |
| TC-02 | 잘못된 차량 번호 입력 | 입차 거부 | TODO |
| TC-03 | 동일 차량 중복 입차 | 입차 거부 | TODO |
| TC-04 | 주차 공간 만차 | 입차 거부 | TODO |
| TC-05 | 입차 후 잔여 공간 확인 | 잔여 공간 1 감소 | TODO |
| TC-06 | 기본 시간 이내 요금 계산 | 기본 요금 적용 | TODO |
| TC-07 | 기본 시간 초과 | 추가 요금 적용 | TODO |
| TC-08 | 현금 결제 | 결제 기록 생성 | TODO |
| TC-09 | 카드 결제 | 결제 기록 생성 | TODO |
| TC-10 | 동일 주차 기록 중복 결제 | 결제 거부 | TODO |
| TC-11 | 미결제 차량 출차 | 출차 거부 | TODO |
| TC-12 | 결제 완료 차량 출차 | 출차 승인 및 공간 해제 | TODO |
| TC-13 | 미등록 차량 출차 | 출차 거부 | TODO |
| TC-14 | 주차 중인 차량 위치 조회 | 정확한 위치 출력 | TODO |
| TC-15 | 미등록 차량 위치 조회 | 오류 메시지 출력 | TODO |
| TC-16 | 출차 완료 차량 위치 조회 | 현재 주차 차량 없음 안내 | TODO |
| TC-17 | 출차 후 잔여 공간 확인 | 잔여 공간 1 증가 | TODO |
| TC-18 | 차단기 상태 변경 | OPEN 이후 CLOSED 복귀 | TODO |
| TC-19 | 전체 입차-결제-출차 연동 | 전체 프로세스 정상 작동 | TODO |
| TC-20 | 프로그램 재실행 | 인메모리 데이터 초기화 | TODO |

## 15. 개발 전 공통 협의 사항

아래 항목은 프로젝트 제안서에서 구체적인 값이 확정되지 않았으므로 개발 시작 전에 팀원 간 협의를 통해 결정한다.

- [ ] Java 및 JavaFX 버전
- [ ] Maven 또는 Gradle 사용 여부
- [ ] 전체 주차 면수
- [ ] 주차 구역 및 면 번호 체계
- [ ] 차량 번호 유효성 검사 기준
- [ ] 기본 주차 시간 및 기본 요금
- [ ] 추가 요금 및 초과 시간 계산 단위
- [ ] 주차 시간의 분 단위 올림 및 내림 정책
- [ ] 결제 이후 출차까지의 허용 시간 및 추가 요금 정책
- [ ] 차단기 개방 유지 시간
- [ ] 공통 서비스 메서드 및 예외 처리 방식
- [ ] 개발 일정 및 최종 제출일

## 16. 구현 범위 및 제한 사항

- 실제 카메라 및 OCR 기술은 사용하지 않는다.
- 실제 차단기 하드웨어는 연결하지 않는다.
- 실제 금융 결제 시스템은 사용하지 않는다.
- 별도의 데이터베이스는 사용하지 않는다.
- 모든 데이터는 ArrayList 기반 인메모리 방식으로 관리한다.
- 프로그램 종료 시 저장된 데이터는 초기화된다.
- 다중 사용자 접속 및 네트워크 기반 기능은 구현 범위에서 제외한다.

## 17. 최종 완료 기준 (Definition of Done)

- [ ] Developer A 담당 기능 전체 구현
- [ ] Developer B 담당 기능 전체 구현
- [ ] 공통 데이터 모델 및 서비스 연동 완료
- [ ] JavaFX UI 구현 완료
- [ ] 입차부터 결제 및 출차까지 전체 프로세스 정상 작동
- [ ] 주차 공간 및 차량 기록의 데이터 일관성 확보
- [ ] 주요 예외 상황 처리 완료
- [ ] 전체 테스트 케이스 통과
- [ ] GitHub main 브랜치 최종 병합
- [ ] README 및 실행 방법 작성
- [ ] 최종 프로젝트 시연 준비 완료
