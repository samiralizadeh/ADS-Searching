import java.util.*;

public class Task3 {

    private Map<Integer, Set<Integer>> followMap;
    private Map<Integer, List<int[]>> tweets;
    private int time;

    public Task3() {
        followMap = new HashMap<>();
        tweets = new HashMap<>();
        time = 0;
    }

    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId, new ArrayList<>());
        tweets.get(userId).add(new int[]{time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->b[0]-a[0]);

        followMap.putIfAbsent(userId, new HashSet<>());
        followMap.get(userId).add(userId);

        for(int user : followMap.get(userId)) {
            if(tweets.containsKey(user)) {
                for(int[] t : tweets.get(user)) {
                    pq.add(t);
                }
            }
        }

        List<Integer> res = new ArrayList<>();

        int count = 0;
        while(!pq.isEmpty() && count < 10) {
            res.add(pq.poll()[1]);
            count++;
        }

        return res;
    }

    public void follow(int followerId, int followeeId) {
        followMap.putIfAbsent(followerId, new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if(followMap.containsKey(followerId)) {
            followMap.get(followerId).remove(followeeId);
        }
    }
}