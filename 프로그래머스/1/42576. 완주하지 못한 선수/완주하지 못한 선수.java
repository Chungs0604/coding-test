import java.util.*;    
class Solution {
        public String solution(String[] participant, String[] completion) {
           String answer = "";

            ArrayList<String> completions = new ArrayList<>(List.of(completion));
            HashMap<String, Integer> participantMap = new HashMap<>();

            for (String key : participant) {
                participantMap.put(key, participantMap.getOrDefault(key, 0) + 1);
            }

            for (String complete : completions) {
                participantMap.put(complete, participantMap.getOrDefault(complete, 0) - 1);
            }

            Set<String> keys = participantMap.keySet();
            for (String key : keys) {
                if (participantMap.get(key) != 0) {
                    answer = key;
                    break;
                }
            }
            return answer;
        }
    }