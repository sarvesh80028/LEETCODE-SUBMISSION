class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        int count = 0;
        ArrayList<Integer>arr = new ArrayList<>();
        int i = 0, j = 0;
        int n = bulbs.size();
        while(j<n){
            if(bulbs.get(i)==bulbs.get(j)) j++;
            else{
                count = j-i;
                if(count%2!=0){
                    arr.add(bulbs.get(i));
                }
                i = j;
            }
        }
        count = j - i;
        if(count%2!=0) arr.add(bulbs.get(i));
        return arr;
    }
}