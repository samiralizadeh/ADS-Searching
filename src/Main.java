import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Task1 t1 = new Task1();
        System.out.println(t1.lastStoneWeight(new int[]{2,7,4,1,8,1}));

        Task2 t2 = new Task2(3, new int[]{4,5,8,2});
        System.out.println(t2.add(3));

        Task3 t3 = new Task3();
        t3.postTweet(1, 5);
        t3.postTweet(1, 3);
        t3.postTweet(2, 6);
        t3.follow(1, 2);
        System.out.println(t3.getNewsFeed(1));

        Task4 t4 = new Task4();
        System.out.println(t4.leastInterval(
                new char[]{'A','A','A','B','B','B'}, 2));

        Task5 t5 = new Task5();
        System.out.println(t5.findKthLargest(new int[]{3,2,1,5,6,4}, 2));

        Task6 t6 = new Task6();
        int[][] result = t6.kClosest(
                new int[][]{{1,3},{-2,2}}, 1);
        System.out.println(Arrays.deepToString(result));

        Task7 t7 = new Task7();
        t7.addNum(1);
        t7.addNum(2);
        System.out.println(t7.findMedian());
    }
}