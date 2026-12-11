class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

      int collect =0;
      int pay=0;
      int tank=0;
      int start=0;

      for(int i=0;i<gas.length;i++) {
        collect +=gas[i];
        pay +=cost[i];
        tank += gas[i] - cost[i];

        if(tank < 0) {
            start = i+1;
            tank=0;
        }

        
      }  
      if(collect < pay){
            return -1;
        }
      return start;

    }
}
