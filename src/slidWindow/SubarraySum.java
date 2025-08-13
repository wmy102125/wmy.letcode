package slidWindow;

import java.util.ArrayList;
import java.util.List;

/**
 * 560. 和为 K 的子数组
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums 和一个整数 k ，请你统计并返回 该数组中和为 k 的子数组的个数 。
 * <p>
 * 子数组是数组中元素的连续非空序列。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：nums = [1,1,1], k = 2
 * 输出：2
 * 示例 2：
 * <p>
 * 输入：nums = [1,2,3], k = 3
 * 输出：2
 */
public class SubarraySum {
    public int subarraySum(int[] nums, int k) {
        int left = Integer.MAX_VALUE;
        int count = 0;
        int sum = 0;
        List<List<Integer>> list = new ArrayList<>();
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] < k) {
                left = Math.min(left, right);
                sum = sum(nums, left, right);
            }
            if (sum == k) {
                if(nums[left]!=nums[right]){
                    count++;
                }
                count++;
                left++;
                sum = 0;


            }

        }
        return count;
    }

    private int sum(int[] nums, int left, int right) {
        int sum = 0;
        for (int i = left; i <= right; i++) {
            sum += nums[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 1, 1};
        int k = 2;
       // System.out.println(new SubarraySum().subarraySum(nums, k));
        nums = new int[]{1,2,3};
        k = 3;
        System.out.println(new SubarraySum().subarraySum(nums, k));
    }
}
