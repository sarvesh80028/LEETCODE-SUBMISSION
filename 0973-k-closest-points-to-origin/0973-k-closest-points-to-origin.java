class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Triplet>pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<points.length;i++){
            int x = points[i][0];
            int y = points[i][1];
            int dist = x*x + y*y;
            pq.add(new Triplet(dist,x,y));
            if(pq.size()>k) pq.remove();
        }
        int[][]result = new int[k][2];
        int i = 0;
        while(pq.size()>0){
            Triplet top = pq.remove();
            result[i][0] = top.x;
            result[i][1] = top.y;
            i++;
        }
        return result;
    }
}
class Triplet implements Comparable<Triplet>{
    int dist;
    int x;
    int y;
    Triplet(int dist,int x,int y){
        this.dist = dist;
        this.x = x;
        this.y = y;
    }
    public int compareTo(Triplet t){
        return Integer.compare(this.dist,t.dist);
    }
}