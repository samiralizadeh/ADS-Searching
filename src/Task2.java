import java.util.PriorityQueue;

public class Task2 {

    private PriorityQueue<Integer> pq;
    private int k;

    public Task2(int k, int[] nums) {
        this.k = k;
        pq = new PriorityQueue<>();

        for(int n : nums) add(n);
    }

    public int add(int val) {
        pq.add(val);

        if(pq.size() > k) {
            pq.poll();
        }

        return pq.peek();
    }
}