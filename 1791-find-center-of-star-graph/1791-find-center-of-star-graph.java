class Solution {
    public int findCenter(int[][] edges) {
           int val=0;
           if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]){
               val=edges[0][0];
           }
           else{
             val=edges[0][1];
           }
           return val;
    }
}