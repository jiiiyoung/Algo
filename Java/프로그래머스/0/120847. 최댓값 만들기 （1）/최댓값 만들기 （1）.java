class Solution {
    public int solution(int[] numbers) {
        int maxOne = 0;
        int maxTwo = 0;

        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] > maxOne){
                maxTwo = maxOne;
                maxOne = numbers[i];
            }else if(numbers[i] > maxTwo){
                maxTwo = numbers[i];
            }
        }
        
        return maxOne * maxTwo; 
    }
}