import java.util.ArrayDeque;
import java.util.List;

class Solution {
    public String solution(String[] cards1, String[] cards2, String[] goal) {
       String answer = "";

        ArrayDeque<String> cards_1 = new ArrayDeque<>(List.of(cards1));
        ArrayDeque<String> cards_2 = new ArrayDeque<>(List.of(cards2));
        ArrayDeque<String> goals = new ArrayDeque<>(List.of(goal));

        while (!goals.isEmpty()) {

            if ((cards_1.peek() != null) && cards_1.peek().equals(goals.peek())) {
                cards_1.pop();
                goals.pop();
            } else if ((cards_2.peek() != null) && cards_2.peek().equals(goals.peek())) {
                cards_2.pop();
                goals.pop();
            } else {
                answer = "No";
                return answer;
            }
        }

        answer = "Yes";
        return answer;
    }
}