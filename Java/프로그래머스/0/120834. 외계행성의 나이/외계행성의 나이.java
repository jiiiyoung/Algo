class Solution {
    public String solution(int age) {
        int len = String.valueOf(age).length();
        StringBuilder answer = new StringBuilder();

        while (len-- > 0) {
            int num = age / (int)Math.pow(10, len);
            age = age % (int) Math.pow(10, len);
            int ch = num + 'a';
            answer.append((char) ch);
        }
        return answer.toString();


    }
}