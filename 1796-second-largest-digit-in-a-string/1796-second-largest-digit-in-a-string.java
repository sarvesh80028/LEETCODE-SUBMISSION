class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(s.charAt(i)>='0'&&s.charAt(i)<='9'){
                if(s.charAt(i)-'0'>max1){
                    max2 = Math.max(max1,max2);
                    max1 = s.charAt(i)-'0';
                }
                else if(s.charAt(i)-'0'<max1 && s.charAt(i)>max2){
                    max2 = Math.max(max2,s.charAt(i)-'0');
                }
            }
        }
        if(max2 == Integer.MIN_VALUE) return -1;
        return max2;
    }
}