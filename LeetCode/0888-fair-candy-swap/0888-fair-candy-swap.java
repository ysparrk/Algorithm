class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {

        int total = 0;
        for (int candy : aliceSizes) {
            total += candy;
        }

        int bobTotal = 0;
        Set<Integer> bobCandySet = new HashSet<>();
        for (int candy : bobSizes) {
            bobTotal += candy;
            bobCandySet.add(candy);
        }

        int halfDifference = (total - bobTotal) >> 1;

        for (int aliceCandy : aliceSizes) {
            int targetBobCandy = aliceCandy - halfDifference;

            if (bobCandySet.contains(targetBobCandy)) {
                return new int[] {aliceCandy, targetBobCandy};
            }
        }

        return null;
    }
}
