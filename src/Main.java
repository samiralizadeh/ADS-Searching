import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Task1 t1 = new Task1();
        System.out.println(t1.lastStoneWeight(new int[]{2,7,4,1,8,1}));

        Task2 t2 = new Task2(3, new int[]{4,5,8,2});
        System.out.println(t2.add(3));

        Task5 t5 = new Task5();
        System.out.println(t5.findKthLargest(new int[]{3,2,1,5,6,4}, 2));

        Task7 t7 = new Task7();
        t7.addNum(1);
        t7.addNum(2);
        System.out.println(t7.findMedian());
    }
}