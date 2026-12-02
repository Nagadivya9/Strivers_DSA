
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        Queue<Integer> queue = new LinkedList<>();

        for(int[] pre: prerequisites)
        {
            int course = pre[0];
            int prerequisite = pre[1];
            indegree[course]++;
            adj.get(prerequisite).add(course);
        }

        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
            {
                queue.offer(i);
            }
        }

        int[] courseOrder = new int[numCourses];
        int processedCourses = 0;
        while(!queue.isEmpty())
        {
            int currCourse = queue.poll();
            courseOrder[processedCourses++]=currCourse;

            for(int dependentCourse: adj.get(currCourse))
            {
                indegree[dependentCourse]--;
                if(indegree[dependentCourse]==0)
                {
                    queue.offer(dependentCourse);
                }
            }
        }

        return processedCourses == numCourses ? courseOrder : new int[0];

    }
}