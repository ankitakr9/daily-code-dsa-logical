public class carPooling1 {

    public static boolean carPooling(int[][] trips, int capacity) {

        int m[] = new int[1001];

        // Step 1: Store passenger pickup and drop-off changes
        for (int a[] : trips) {
            m[a[1]] += a[0];
            m[a[2]] -= a[0];
        }

        // Step 2: Iterate over m[] and update remaining capacity
        for (int i = 0; capacity >= 0 && i < 1001; i++) {
            capacity -= m[i];
        }

        // Step 3: Check whether capacity is valid
        return capacity >= 0;
    }

    public static void main(String[] args) {

        int[][] trips = {
                { 2, 1, 5 },
                { 3, 3, 7 }
        };

        int capacity = 5;

        boolean result = carPooling(trips, capacity);

        System.out.println("Can complete all trips: " + result);
    }
}