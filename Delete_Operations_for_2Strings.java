class Solution {
    public int minDistance(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        int [][]dp =new int[m+1][n+1];
        for(int[]row : dp){
            Arrays.fill(row,-1);
        }

        int lcs =  fun(s1,s2,m,n,0,0,dp);
        return m+n-(2*lcs);


    }

    int fun(String s1 , String s2 , int m , int n, int i, int j , int[][]dp){

        if(i==m || j==n) return 0;
       // if(i==j) return 0;

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        if(s1.charAt(i) == s2.charAt(j)){
            return dp[i][j] =  1+ fun(s1,s2,m,n,i+1,j+1,dp);
        }

        int c1 = fun(s1,s2,m,n,i+1,j,dp);
        int c2 = fun(s1,s2,m,n,i,j+1,dp);

        return dp[i][j] = Math.max(c1,c2);

    }
}
