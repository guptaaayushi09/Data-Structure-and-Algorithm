class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] dist = new int[m][n];
        Queue<int[]> queue = new LinkedList<>();

        for(int i = 0;i<m;i++){
            Arrays.fill(dist[i],-1);

           for(int j = 0;j<n;j++){
            if(mat[i][j] == 0) {
                dist[i][j] = 0;
                queue.offer(new int[]{i,j});
            }
           }
        }

        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};

        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            for(int[] dir: dirs){
                int nr = curr[0] + dir[0];
                int nc = curr[1] + dir[1];
                if(nr>=0 && nc>=0 && nr < m && nc < n && dist[nr][nc] == -1){
                    dist[nr][nc] = dist[curr[0]][curr[1]]+1;
                    queue.offer(new int[]{nr,nc}); 
                }
            }
        }
        return dist;

    }
}