public class Task4 {
    public int leastInterval(char[] tasks, int n) {

        int[] count = new int[26];

        for(char c : tasks) {
            count[c - 'A']++;
        }

        int max = 0;
        for(int c : count) {
            if(c > max) max = c;
        }

        int maxCount = 0;
        for(int c : count) {
            if(c == max) maxCount++;
        }

        return Math.max(tasks.length, (max - 1) * (n + 1) + maxCount);
    }
}