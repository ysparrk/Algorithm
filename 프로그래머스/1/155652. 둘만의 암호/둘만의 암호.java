class Solution {
    public String solution(String s, String skip, int index) {
        StringBuilder answer = new StringBuilder();
        String alpha = "abcdefghijklmnopqrstuvwxyz";

        for (char c : skip.toCharArray()) {
            alpha = alpha.replace(String.valueOf(c), "");
        }

        for (char c : s.toCharArray()) {
            answer.append(
                alpha.charAt((alpha.indexOf(c) + index) % alpha.length())
            );
        }

        return answer.toString();
    }
}