class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int balance = 0;
        int minBalance = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            balance += gas[i] - cost[i];
            if (balance < minBalance) {
                minBalance = balance;
                start = i + 1;
            }
        }

        if (balance < 0) {
            return -1;
        }
        if (start == gas.length) {
            return 0;
        }
        return start;
    }
}