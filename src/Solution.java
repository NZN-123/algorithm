import java.util.*;

class Solution {
    boolean solution(String s) {
        boolean answer = true;
        Deque<Character> stack = new ArrayDeque<>();
        // TODO: 여기에 풀어보세요!
        for (int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if (c == '('){
                stack.add(c);
            } else if (stack.isEmpty()){
                answer = false;
                break;
            } else {
                stack.pop();
            }
        }
        if(!stack.isEmpty()) {
            answer = false;
        }
        return answer;
    }

    // 테스트 케이스는 AI한테 작성 시켰습니다.
    // 이번 문제는 WTL시간에 서로 이번 알고리즘을 같이 풀어보는 시간을 가졌는데 저는 혼자서 못풀겠어서 다른 팀원들이 공유해준 코드와 강사님의
    // 강의자료(정답 X)를 같이 보면서 같이 진행 하였고 마지막 if문에서 막혀서 팀원들의 도움을 받았습니다. 제가 약하다고 생각하는 부분은 문법과
    // 첫 문제 기틀 잡기라고 생각합니다 요 몇주 사이에 처음보는 문법들을 계속 머리에 집어 넣다 보니까 문법들을 까먹는 문제와 알고리즘 문제를 째
    // 려 본 후 문제를 제 방식대로 풀어보지만 안되서 강의자료를 찾아보고 다시 적용하고의 반복을 하다 계속 막혀 팀원들의 도움을 통해 이번 코드
    // 과제를 빠져나왔습니다.

    // 막혔던 부분은 먼저 위에서 언급했다싶이 첫 문제의 기틀을 잡는데 힘들었습니다. 또 마지막 if문을 생각하는데에서 막혔습니다. if 마지막 스택
    // 이 ")" 이었을 때를 생각하지 못했습니다.

    public static void main(String[] args) {
        Solution sol = new Solution();

        // 테스트 케이스 1
        boolean result1 = sol.solution("()()");
        System.out.println("테스트 1) " + (result1 == true ? "✅ PASS" : "❌ FAIL") + " (결과: " + result1 + ", 기댓값: true)");

        // 테스트 케이스 2
        boolean result2 = sol.solution("(())()");
        System.out.println("테스트 2) " + (result2 == true ? "✅ PASS" : "❌ FAIL") + " (결과: " + result2 + ", 기댓값: true)");

        // 테스트 케이스 3
        boolean result3 = sol.solution(")()(");
        System.out.println("테스트 3) " + (result3 == false ? "✅ PASS" : "❌ FAIL") + " (결과: " + result3 + ", 기댓값: false)");

        // 테스트 케이스 4
        boolean result4 = sol.solution("(()(");
        System.out.println("테스트 4) " + (result4 == false ? "✅ PASS" : "❌ FAIL") + " (결과: " + result4 + ", 기댓값: false)");
    }
}