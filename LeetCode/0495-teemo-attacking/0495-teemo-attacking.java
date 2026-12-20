class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int answer = 0;

        for (int i = 1; i < timeSeries.length; i++) {
            int gap = timeSeries[i] - timeSeries[i - 1];

            answer += Math.min(gap, duration);
        }

        return answer + duration;
    }
}