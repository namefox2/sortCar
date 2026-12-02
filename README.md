# SortCar

차량 사이즈와 화물(물류) 사이즈에 따라 배차 견적을 산출하는 안드로이드 앱입니다.
**React Native (JavaScript)** 기반입니다.

- 패키지 이름(applicationId): `com.withlife.sortcar`

> 현재는 프로젝트 골격만 구성된 상태이며, 기능은 아직 구현되지 않았습니다.

## 폴더 구조

```
.
├── App.js                       # 앱 진입 컴포넌트
├── index.js                     # React Native 등록
├── src/
│   ├── screens/
│   │   ├── QuoteInputScreen.js  # 견적 입력 화면
│   │   └── QuoteResultScreen.js # 견적 결과 화면
│   ├── components/
│   │   ├── VehicleSizeSelector.js # 차량 사이즈 선택
│   │   └── CargoSizeInput.js      # 화물 사이즈 입력
│   ├── constants/vehicles.js    # 차량 규격 데이터
│   ├── services/quoteCalculator.js # 견적 계산 로직
│   └── utils/                   # 공통 유틸
├── __tests__/                   # Jest 테스트
└── android/                     # 안드로이드 네이티브 프로젝트 (Android Studio에서 열기)
```

## 개발 환경 준비

- Node.js 22.11 이상
- JDK 17 이상 (Android Studio 내장 JDK 사용 가능)
- Android Studio + Android SDK
- 참고: https://reactnative.dev/docs/set-up-your-environment

## 실행 방법

1. 의존성 설치 (최초 1회)

   ```sh
   npm install
   ```

2. Metro 번들러 실행

   ```sh
   npm start
   ```

3. 앱 실행 (에뮬레이터 실행 또는 기기 연결 후, 다른 터미널에서)

   ```sh
   npm run android
   ```

### Android Studio에서 열기

- **File > Open** 에서 저장소 루트가 아닌 **`android/` 폴더**를 선택합니다.
- 반드시 먼저 `npm install`을 해야 Gradle Sync가 성공합니다 (`node_modules` 안의 React Native Gradle 플러그인을 사용).
- Metro(`npm start`)를 띄운 상태에서 Android Studio의 Run 버튼으로 실행할 수 있습니다.
