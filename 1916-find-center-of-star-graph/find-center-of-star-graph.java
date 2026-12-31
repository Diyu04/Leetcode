class Solution {
    public int findCenter(int[][] edges) {
        // 2==1  2==2 
         if(edges[1][0] == edges[0][0] || edges[1][0] == edges[0][1]){
            return edges[1][0];
        }
        return edges[1][1];
    }
}