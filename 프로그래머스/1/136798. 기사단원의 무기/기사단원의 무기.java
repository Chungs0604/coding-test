import java.util.*;
class Solution {
    public int solution(int number, int limit, int power) {
        int answer = 0;

        ArrayList<Integer> arr = new ArrayList<>(); // 약수 받을 ArrayList

        HashMap<Integer, Integer> numberAndPowerMap = new HashMap<>();

        for (int n = 1; n <= number; n++) {
            int sqrt = (int) Math.sqrt(n); // 100의 제곱근은 10
            for(int i = 1; i <= sqrt; i++){
                if(n % i == 0 ){ // 약수 중 작은 수 저장
                        arr.add(i);
                        if(n / i !=i){ // 약수 중 큰 수 저장
                        arr.add(n / i);
                    }
                }
            }
            numberAndPowerMap.put(n, arr.size());
            arr = new ArrayList<>();
        }

        Set<Integer> keys = numberAndPowerMap.keySet();
        for (Integer key : keys) {
            if (numberAndPowerMap.get(key) > limit) {
                numberAndPowerMap.put(key, power);
            }
        }
        Collection<Integer> values = numberAndPowerMap.values();

        for (Integer value : values) {
            answer = answer + value;
        }

        return answer;
    }
}