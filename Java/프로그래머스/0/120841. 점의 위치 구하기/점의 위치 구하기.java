class Solution {
    public int solution(int[] dot) {
        if(dot[0] * dot[1] > 0){
            return dot[0] < 0 ? 3 : 1;
        }else{
            return dot[0] < 0 ? 2 : 4;
        }
    }
}