//we have to submit the index
//jb tak positive nhi hoga we cant return

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int n = gas.length;

        int startidx = 0;
        int totalgas = 0;
        int currGas = 0;

        for (int i = 0; i < n; i++) {

            currGas += gas[i] - cost[i];

            totalgas += gas[i] - cost[i];

            if (currGas < 0) {

                startidx = i + 1;

                currGas = 0;
            }
        }

        if (totalgas < 0) {
            return -1;
        }

        return startidx;
    }
}
