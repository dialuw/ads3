import java.util.*;

// ============================================
// ЗАДАЧА 1: Last Stone Weight
// ============================================
class LastStoneWeight {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        while (maxHeap.size() > 1) {
            int first = maxHeap.poll();
            int second = maxHeap.poll();
            if (first != second) {
                maxHeap.offer(first - second);
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
    }
}

// ============================================
// ЗАДАЧА 2: Kth Largest in a Stream (ИСПРАВЛЕНА)
// ============================================
class KthLargest {
    private PriorityQueue<Integer> minHeap;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        // Добавляем элементы напрямую
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
    }

    public int add(int val) {
        minHeap.offer(val);
        if (minHeap.size() > k) {
            minHeap.poll();
        }
        return minHeap.peek();
    }
}

// ============================================
// ЗАДАЧА 3: Design Twitter
// ============================================
class Twitter {
    private static int timeStamp = 0;
    private Map<Integer, Set<Integer>> followers;
    private Map<Integer, List<Tweet>> tweets;

    private static class Tweet {
        int id;
        int time;
        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    public Twitter() {
        followers = new HashMap<>();
        tweets = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId, new ArrayList<>());
        tweets.get(userId).add(new Tweet(tweetId, timeStamp++));
    }

    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> followees = new HashSet<>(followers.getOrDefault(userId, new HashSet<>()));
        followees.add(userId);

        List<Tweet> allTweets = new ArrayList<>();
        for (int followee : followees) {
            if (tweets.containsKey(followee)) {
                allTweets.addAll(tweets.get(followee));
            }
        }

        allTweets.sort((a, b) -> b.time - a.time);

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < Math.min(10, allTweets.size()); i++) {
            result.add(allTweets.get(i).id);
        }
        return result;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        followers.putIfAbsent(followerId, new HashSet<>());
        followers.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followers.containsKey(followerId)) {
            followers.get(followerId).remove(followeeId);
        }
    }
}

// ============================================
// ЗАДАЧА 4: Task Scheduler
// ============================================
class TaskScheduler {
    public int leastInterval(char[] tasks, int n) {
        if (n == 0) return tasks.length;

        int[] freq = new int[26];
        for (char c : tasks) {
            freq[c - 'A']++;
        }

        Arrays.sort(freq);
        int maxFreq = freq[25];
        int maxCount = 0;
        for (int i = 25; i >= 0 && freq[i] == maxFreq; i--) {
            maxCount++;
        }

        int result = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(result, tasks.length);
    }
}

// ============================================
// ЗАДАЧА 5: Kth Largest Element in Array
// ============================================
class KthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
}

// ============================================
// ЗАДАЧА 6: K Closest Points to Origin
// ============================================
class KClosestPoints {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) ->
                (b[0]*b[0] + b[1]*b[1]) - (a[0]*a[0] + a[1]*a[1])
        );

        for (int[] point : points) {
            maxHeap.offer(point);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k && !maxHeap.isEmpty(); i++) {
            result[i] = maxHeap.poll();
        }
        return result;
    }
}

// ============================================
// ЗАДАЧА 7: Find Median from Data Stream
// ============================================
class MedianFinder {
    private PriorityQueue<Integer> maxHeap;
    private PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>((a, b) -> b - a);
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
        } else {
            minHeap.offer(num);
        }

        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        } else if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() == minHeap.size()) {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        } else {
            return maxHeap.peek();
        }
    }
}

// ============================================
// ГЛАВНЫЙ КЛАСС ДЛЯ ЗАПУСКА
// ============================================
public class LeetCodeDemo {
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("ЗАДАЧИ ИЗ ASSIGNMENT 3.2");
        System.out.println("============================================================");

        // Задача 1
        System.out.println("\n========== ЗАДАЧА 1: Last Stone Weight ==========");
        LastStoneWeight task1 = new LastStoneWeight();
        System.out.println("  [2,7,4,1,8,1] -> " + task1.lastStoneWeight(new int[]{2,7,4,1,8,1}));
        System.out.println("  [1] -> " + task1.lastStoneWeight(new int[]{1}));
        System.out.println("  [2,2] -> " + task1.lastStoneWeight(new int[]{2,2}));

        // Задача 2 (исправлена)
        System.out.println("\n========== ЗАДАЧА 2: Kth Largest in a Stream ==========");
        KthLargest kthLargest = new KthLargest(3, new int[]{4, 5, 8, 2});
        System.out.println("  Инициализация: k=3, nums=[4,5,8,2]");
        System.out.println("  add(3) -> " + kthLargest.add(3));
        System.out.println("  add(5) -> " + kthLargest.add(5));
        System.out.println("  add(10) -> " + kthLargest.add(10));
        System.out.println("  add(9) -> " + kthLargest.add(9));
        System.out.println("  add(4) -> " + kthLargest.add(4));

        // Задача 3
        System.out.println("\n========== ЗАДАЧА 3: Design Twitter ==========");
        Twitter twitter = new Twitter();
        twitter.postTweet(1, 5);
        twitter.postTweet(1, 3);
        twitter.postTweet(1, 2);
        twitter.postTweet(2, 6);
        twitter.follow(1, 2);
        twitter.follow(2, 1);
        System.out.println("  getNewsFeed(1) -> " + twitter.getNewsFeed(1));
        twitter.unfollow(1, 2);
        System.out.println("  После unfollow(1,2) -> " + twitter.getNewsFeed(1));

        // Задача 4
        System.out.println("\n========== ЗАДАЧА 4: Task Scheduler ==========");
        TaskScheduler task4 = new TaskScheduler();
        System.out.println("  [A,A,A,A,B,B,B,B], n=2 -> " +
                task4.leastInterval(new char[]{'A','A','A','A','B','B','B','B'}, 2));
        System.out.println("  [A,A,A,A,B,B,B,B], n=0 -> " +
                task4.leastInterval(new char[]{'A','A','A','A','B','B','B','B'}, 0));

        // Задача 5
        System.out.println("\n========== ЗАДАЧА 5: Kth Largest Element in Array ==========");
        KthLargestElement task5 = new KthLargestElement();
        System.out.println("  [3,2,1,5,6,4], k=2 -> " +
                task5.findKthLargest(new int[]{3,2,1,5,6,4}, 2));
        System.out.println("  [3,2,3,1,2,4,5,5,6], k=4 -> " +
                task5.findKthLargest(new int[]{3,2,3,1,2,4,5,5,6}, 4));

        // Задача 6
        System.out.println("\n========== ЗАДАЧА 6: K Closest Points to Origin ==========");
        KClosestPoints task6 = new KClosestPoints();
        int[][] points1 = {{1,3}, {-2,2}};
        int[][] points2 = {{3,3}, {5,-1}, {-2,4}};
        System.out.println("  [[1,3],[-2,2]], k=1 -> " +
                Arrays.deepToString(task6.kClosest(points1, 1)));
        System.out.println("  [[3,3],[5,-1],[-2,4]], k=2 -> " +
                Arrays.deepToString(task6.kClosest(points2, 2)));

        // Задача 7
        System.out.println("\n========== ЗАДАЧА 7: Find Median from Data Stream ==========");
        MedianFinder medianFinder = new MedianFinder();
        medianFinder.addNum(1);
        System.out.println("  addNum(1) -> median = " + medianFinder.findMedian());
        medianFinder.addNum(2);
        System.out.println("  addNum(2) -> median = " + medianFinder.findMedian());
        medianFinder.addNum(3);
        System.out.println("  addNum(3) -> median = " + medianFinder.findMedian());
        medianFinder.addNum(4);
        System.out.println("  addNum(4) -> median = " + medianFinder.findMedian());

        System.out.println("\n============================================================");
        System.out.println("✅ ВСЕ ЗАДАЧИ ВЫПОЛНЕНЫ УСПЕШНО!");
        System.out.println("============================================================");
    }
}