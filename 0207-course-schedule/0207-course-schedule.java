class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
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

        while(!queue.isEmpty())
        {
            int currCourse = queue.poll();
            numCourses--;

            for(int dependentCourse: adj.get(currCourse))
            {
                indegree[dependentCourse]--;
                if(indegree[dependentCourse]==0)
                {
                    queue.offer(dependentCourse);
                }
            }
        }

        return numCourses == 0;

    }
}