/**
 * 견적 입력 화면
 * - 차량 사이즈 선택
 * - 화물(물류) 사이즈/중량 입력
 * - 견적 요청
 */

import { StyleSheet, Text, View } from 'react-native';

export default function QuoteInputScreen() {
  // TODO: VehicleSizeSelector, CargoSizeInput 배치 및 견적 요청 버튼 구현
  return (
    <View style={styles.container}>
      <Text style={styles.title}>배차 견적</Text>
      <Text>견적 입력 화면 (준비 중)</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
  title: {
    fontSize: 24,
    fontWeight: 'bold',
    marginBottom: 8,
  },
});
