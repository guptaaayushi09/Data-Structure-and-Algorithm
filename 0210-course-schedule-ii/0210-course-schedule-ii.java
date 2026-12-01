class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int[] p :prerequisites){
            indegree[p[0]]++;
            adj.get(p[1]).add(p[0]);
        }
        Queue<Integer> queue = new LinkedList<>();
        for(int i =0;i<numCourses;i++){
            if(indegree[i]==0) queue.offer(i);
        }

        int[] ans = new int[numCourses];
        int index=0;
        while(!queue.isEmpty()){
            int course = queue.poll();
            ans[index] = course;
            index++;
            for(int neighbor : adj.get(course)){
                indegree[neighbor]--;
                if(indegree[neighbor]==0) queue.offer(neighbor);
            }
        }

        return index ==numCourses? ans: new int[0];
    }

}