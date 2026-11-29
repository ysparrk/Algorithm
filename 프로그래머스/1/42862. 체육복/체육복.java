import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        n -= lost.length;

        Arrays.sort(lost);
        Arrays.sort(reserve);

        List<Integer> lostList = new ArrayList<>();
        List<Integer> reserveList = new ArrayList<>();

        for (int l : lost) {
            lostList.add(l);
        }

        for (int r : reserve) {
            reserveList.add(r);
        }

        for (int l : lost) {
            if (reserveList.contains(l)) {
                n++;
                reserveList.remove(Integer.valueOf(l));
            } else if (reserveList.contains(l - 1) 
                    && !lostList.contains(l - 1)) {
                n++;
                reserveList.remove(Integer.valueOf(l - 1));
            } else if (reserveList.contains(l + 1) 
                    && !lostList.contains(l + 1)) {
                n++;
                reserveList.remove(Integer.valueOf(l + 1));
            }
        }

        return n;
    }
}