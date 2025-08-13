package map;

import java.util.*;

/**
 * 128. 最长连续序列
 * 已解答
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。
 * <p>
 * 请你设计并实现时间复杂度为 O(n) 的算法解决此问题。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：nums = [100,4,200,1,3,2]
 * 输出：4
 * 解释：最长数字连续序列是 [1, 2, 3, 4]。它的长度为 4。
 * 示例 2：
 * <p>
 * 输入：nums = [0,3,7,2,5,8,4,6,0,1]
 * 输出：9
 * 示例 3：
 * <p>
 * 输入：nums = [1,0,1,2]
 * 输出：3
 */
//tips:(1) 学会问题拆解
//问题：找到最长的连续数字序列。
//
//子问题：
//
//如何快速判断一个数字是否存在？ → HashSet（O(1) 查询）
//
//如何避免重复计算同一个序列？ → 只检查可能的起点（num-1 不存在）
//
//如何计算序列长度？ → 从起点向后扩展，直到序列断开。
//(2) 记住常见优化套路
//连续序列问题：
//
//如果题目涉及 “连续数字”，优先考虑 HashSet / HashMap 存储，利用 O(1) 查询优化。
//
//关键技巧：找序列起点（如 num-1 不存在）。
//
//其他类似问题：
//
//最长递增子序列（LIS） → 动态规划 + 二分查找优化
//
//滑动窗口最大值 → 单调队列
//相似题目
//        217. 存在重复元素（HashSet 去重）
//
//        219. 存在重复元素 II（HashMap 存储索引）
//
//        49. 字母异位词分组（HashMap 分组）
public class LongestConsecutive {
    public int mylongestConsecutive(int[] nums) {
        if (nums.length <= 1) {
            return nums.length;
        }

        TreeSet treeSet = new TreeSet();
        for (int i = 0; i < nums.length; i++) {
            treeSet.add(nums[i]);
        }
        List<Integer> list = treeSet.stream().toList();
        int maxLength = 0;
        int length = 0;
        for (int i = 0; i < list.size()-1; i++) {
            if (list.get(i) + 1 == list.get(i+1)) {
                length++;
            } else {
                length = 0;
            }
            maxLength = Math.max(maxLength, length);
        }
        return maxLength+1;
    }
    public int longestConsecutive(int[] nums) {
        if (nums.length <= 1) {
            return nums.length;
        }
        Set<Integer> set = new HashSet();
        for(int i = 0 ; i < nums.length;i ++){
            set.add(nums[i]);
        }
        int maxLength = 0 ;
        for(Integer num:set){
            //当前不是起点数字
            if(set.contains(num-1)){
                continue;
            }
            Integer startNum = num;
            int length = 0 ;
            while(set.contains(startNum)){
                startNum++;
                length++;
            }
            maxLength = Math.max(maxLength,length);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] nums =new  int[] {100,4,200,1,3,2};
        System.out.println(new LongestConsecutive().longestConsecutive(nums));
        nums = new int[]{0,3,7,2,5,8,4,6,0,1};
        System.out.println(new LongestConsecutive().longestConsecutive(nums));
    }
}
