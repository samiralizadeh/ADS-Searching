import java.util.PriorityQueue;

public class Task7 {

    private PriorityQueue<Integer> left;
    private PriorityQueue<Integer> right;

    public Task7() {
        left = new PriorityQueue<>((a,b)->b-a);
        right = new PriorityQueue<>();
    }

    public void addNum(int num) {
        left.add(num);

        right.add(left.poll());

        if(right.size() > left.size()) {
            left.add(right.poll());
        }
    }

    public double findMedian() {
        if(left.size() > right.size()) return left.peek();
        return (left.peek() + right.peek()) / 2.0;
    }
}