import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

class courseSchedule {

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<Integer>[] adj = new ArrayList[numCourses];
        int[] indegree = new int[numCourses];

        Queue<Integer> queue = new LinkedList<>();

        // Create adjacency list
        for (int i = 0; i < numCourses; i++) {
            adj[i] = new ArrayList<Integer>();
        }

        // Build graph and calculate indegree
        for (int[] x : prerequisites) {
            adj[x[1]].add(x[0]);
            indegree[x[0]]++;
        }

        // Add courses with indegree 0
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0;

        // Kahn's Algorithm (BFS)
        while (!queue.isEmpty()) {

            int c = queue.poll();
            count++;

            for (int j : adj[c]) {
                if (--indegree[j] == 0) {
                    queue.add(j);
                }
            }
        }

        return count == numCourses;
    }

    public static void main(String[] args) {

       courseSchedule  obj = new courseSchedule();

        // Example 1
        int numCourses1 = 2;
        int[][] prerequisites1 = {
            {1, 0}
        };

        System.out.println(obj.canFinish(numCourses1, prerequisites1));

        // Example 2
        int numCourses2 = 2;
        int[][] prerequisites2 = {
            {1, 0},
            {0, 1}
        };

        System.out.println(obj.canFinish(numCourses2, prerequisites2));
    }
}