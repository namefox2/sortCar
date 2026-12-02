/**
 * SortCar - 차량/화물 사이즈 기반 배차 견적 앱
 *
 * @format
 */

import { StatusBar, StyleSheet, View } from 'react-native';
import { SafeAreaProvider } from 'react-native-safe-area-context';
import QuoteInputScreen from './src/screens/QuoteInputScreen';

function App() {
  // TODO: 화면 전환(네비게이션) 구성 - 입력 화면 -> 결과 화면
  return (
    <SafeAreaProvider>
      <StatusBar barStyle="dark-content" />
      <View style={styles.container}>
        <QuoteInputScreen />
      </View>
    </SafeAreaProvider>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
  },
});

export default App;
