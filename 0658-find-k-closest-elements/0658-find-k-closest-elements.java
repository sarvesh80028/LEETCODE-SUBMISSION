class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Pair>pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++){
            int dist = Math.abs(arr[i]-x);
            pq.add(new Pair(dist,arr[i]));
            if(pq.size()>k) pq.remove();
        }
        ArrayList<Integer>result = new ArrayList<>();
        while(pq.size()>0){
            Pair top = pq.remove();
            result.add(top.point);
        }
        Collections.sort(result);
        return result;
    }
}

class Pair implements Comparable<Pair>{
    int dist;
    int point;
    Pair(int dist,int point){
        this.dist = dist;
        this.point = point;
    }
    public int compareTo(Pair p){
        if(this.dist==p.dist){
            return Integer.compare(this.point,p.point);
        }
        return Integer.compare(this.dist,p.dist);
    }
}