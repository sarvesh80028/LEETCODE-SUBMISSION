class Solution {
    public long numberOfWeeks(int[] milestones) {
        long sum = 0;
        long max = Integer.MIN_VALUE;
        int n = milestones.length;
        for(int i=0;i<n;i++){
            max = Math.max(max,milestones[i]);
            sum+= milestones[i];
        }
        long rest = Math.abs(max - sum);
        if(max<=rest+1) return sum;
        return rest*2+1;
    }
}