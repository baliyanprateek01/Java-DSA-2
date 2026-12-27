class Solution {
    public int numberOfSteps(int num) {
        int stepcounter = 0;
        while (num > 0) {
            if (num % 2 == 0) {
                num = (num / 2);
            } else {
                num = (num - 1);
            }
            stepcounter++;
        }
        return stepcounter;
    }
}