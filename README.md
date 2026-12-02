# SortCar

차량 사이즈와 화물(물류) 사이즈에 따라 배차 견적을 산출하는 안드로이드 앱입니다.
**Kotlin + Jetpack Compose** 기반 네이티브 안드로이드 프로젝트입니다.

- 패키지 이름(applicationId): `com.withlife.sortcar`
- minSdk 26 (Android 8.0) / targetSdk 36

> 현재는 프로젝트 골격만 구성된 상태이며, 기능은 아직 구현되지 않았습니다.

## 폴더 구조

```
app/src/main/java/com/withlife/sortcar/
├── MainActivity.kt                  # 앱 진입점
├── ui/
│   ├── navigation/SortCarNavHost.kt # 화면 이동 (입력 -> 결과)
│   ├── screen/
│   │   ├── QuoteInputScreen.kt      # 견적 입력 화면
│   │   └── QuoteResultScreen.kt     # 견적 결과 화면
│   ├── component/
│   │   ├── VehicleSizeSelector.kt   # 차량 사이즈 선택
│   │   └── CargoSizeInput.kt        # 화물 사이즈 입력
│   └── theme/Theme.kt               # 앱 테마
├── data/
│   ├── model/                       # Vehicle, Cargo, Quote 데이터 클래스
│   └── VehicleSpecs.kt              # 차량 규격 데이터
└── domain/QuoteCalculator.kt        # 견적 계산 로직
```

## 실행 방법

1. Android Studio에서 **File > Open** 으로 이 저장소 루트 폴더를 엽니다.
2. Gradle Sync가 끝나면 에뮬레이터/기기를 선택하고 **Run** 버튼을 누릅니다.

별도의 설치 명령은 필요 없습니다. 의존성은 Gradle Sync 때 자동으로 내려받습니다.
