import java.util.*;

public class robBank {

    public static List<Integer> goodDaysToRobBank(int[] security, int time) {

        int size = security.length, cnt = 0;

        int[] pre = new int[size];
        int[] suf = new int[size];

        List<Integer> list = new ArrayList<>();

        // Prefix: Non-increasing
        for (int i = 1; i < size; i++) {

            if (security[i] <= security[i - 1]) {
                cnt++;
            } else {
                cnt = 0;
            }

            pre[i] = cnt;
        }

        cnt = 0;

        // Suffix: Non-decreasing
        for (int i = size - 2; i >= 0; i--) {

            if (security[i] <= security[i + 1]) {
                cnt++;
            } else {
                cnt = 0;
            }

            suf[i] = cnt;
        }

        // Find good days
        for (int i = 0; i < size; i++) {

            if (pre[i] >= time && suf[i] >= time) {
                list.add(i);
            }
        }

        return list;
    }

    public static void main(String[] args) {

        int[] security = {5, 3, 3, 3, 5, 6, 2};

        int time = 2;

        List<Integer> result = goodDaysToRobBank(security, time);

        System.out.println("Good days to rob the bank: " + result);
    }
}