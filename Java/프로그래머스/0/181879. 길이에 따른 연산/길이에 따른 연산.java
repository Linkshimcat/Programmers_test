class Solution {
    public int solution(int[] num_list) {
        int answer = 0;
        int times = 1;
        int arraySize = num_list.length;
        for (int total : num_list) {
            if(arraySize >= 11) {
                answer += total;
            } else if (arraySize <= 10) {
                times *= total;
                answer = times;
            }
        }
        
        return answer;
    }
}