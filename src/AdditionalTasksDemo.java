import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// ==================== ЗАДАЧА 1 ====================
class ValidPalindrome {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

// ==================== ЗАДАЧА 2 ====================
class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }
}

// ==================== ЗАДАЧА 3 ====================
class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }
}

// ==================== ЗАДАЧА 4 ====================
class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int water = Math.min(height[left], height[right]) * (right - left);
            maxWater = Math.max(maxWater, water);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxWater;
    }
}

// ==================== ЗАДАЧА 5 ====================
class TrappingRainWater {
    public int trap(int[] height) {
        if (height == null || height.length < 3) return 0;

        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        return water;
    }
}

// ==================== ГЛАВНЫЙ КЛАСС ====================
public class AdditionalTasksDemo {

    static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("ДОПОЛНИТЕЛЬНЫЕ ЗАДАЧИ (ASSIGNMENT 3.3)");
        System.out.println("============================================================");

        // Задача 1
        System.out.println("\n========== ЗАДАЧА 1: Valid Palindrome ==========");
        ValidPalindrome t1 = new ValidPalindrome();
        System.out.println("  \"A man, a plan, a canal: Panama\" -> " +
                t1.isPalindrome("A man, a plan, a canal: Panama"));

        // Задача 2
        System.out.println("\n========== ЗАДАЧА 2: Two Sum II ==========");
        TwoSumII t2 = new TwoSumII();
        System.out.println("  [2,7,11,15], target=9 -> " +
                Arrays.toString(t2.twoSum(new int[]{2,7,11,15}, 9)));

        // Задача 3
        System.out.println("\n========== ЗАДАЧА 3: 3Sum ==========");
        ThreeSum t3 = new ThreeSum();
        System.out.println("  [-1,0,1,2,-1,-4] -> " + t3.threeSum(new int[]{-1,0,1,2,-1,-4}));

        // Задача 4
        System.out.println("\n========== ЗАДАЧА 4: Container With Most Water ==========");
        ContainerWithMostWater t4 = new ContainerWithMostWater();
        System.out.println("  [1,8,6,2,5,4,8,3,7] -> " + t4.maxArea(new int[]{1,8,6,2,5,4,8,3,7}));

        // Задача 5
        System.out.println("\n========== ЗАДАЧА 5: Trapping Rain Water ==========");
        TrappingRainWater t5 = new TrappingRainWater();
        System.out.println("  [0,1,0,2,1,0,1,3,2,1,2,1] -> " +
                t5.trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));

        System.out.println("\n============================================================");
    }
}