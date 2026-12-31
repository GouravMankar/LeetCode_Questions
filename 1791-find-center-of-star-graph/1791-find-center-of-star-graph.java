class Solution {
    public int findCenter(int[][] edges) {
        int result=0;
        int n=edges.length;
        int prev1=edges[0][0];
        int prev2=edges[0][1];
        // for(int i=1;i<edges.length;i++){
        //     if(prev1==edges[i][0]||prev1==edges[i][1]){
        //         result=prev1;
        //     }else{
        //         result=prev2;
        //     }
        // }

        if(prev1==edges[n-1][0]||prev1==edges[n-1][1]){
            result=prev1;
        }else{
            result=prev2;
        }
        return result;
        

    }
}