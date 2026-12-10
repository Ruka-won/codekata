package programmers.level1;

public class Solution27 {
    public String solution(String phone_number) {
        int length = phone_number.length();
        // 7개의 * 생성
        String starts = "*".repeat(length - 4);
        // 시작 위치를 7부터 시작해서 남는 숫자 넣음
        String tail = phone_number.substring(length - 4);
        return starts + tail;
    }

    public static void main(String[] args) {
        Solution27 a = new Solution27();
        String result = a.solution("01011112222");
        System.out.println("phone_number: " + result);
    }
}
