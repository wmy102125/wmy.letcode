package map;

import java.util.*;

/**
 * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
 * <p>
 * 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
 * <p>
 * 你可以按任意顺序返回答案。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：nums = [2,7,11,15], target = 9
 * 输出：[0,1]
 * 解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
 * 示例 2：
 * <p>
 * 输入：nums = [3,2,4], target = 6
 * 输出：[1,2]
 * 示例 3：
 * <p>
 * 输入：nums = [3,3], target = 6
 * 输出：[0,1]
 */
public class TwoSum {
    public int[] twoSum(int[] nums, int target) {

        /*Map<Integer, List<Integer>> data = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            data.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        for (Map.Entry<Integer, List<Integer>> entry : data.entrySet()) {
            List<Integer> values = entry.getValue();
            int other = target - entry.getKey();
            if (values.size() > 1 &&  entry.getKey() * 2 == target) {
                return new int[]{values.get(0), values.get(1)};
            } else if (data.containsKey(target - entry.getKey())) {
                return new int[]{values.get(0), data.get(target - entry.getKey()).get(0)};
            }
        }
        return null;*/

        Map<Integer, Integer> data = new HashMap<>();
        for(int i = 0 ; i < nums.length;i++){
            if(data.containsKey(target-nums[i])){
                return new int[]{i,data.get(target-nums[i])};
            }
            data.put(nums[i],i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2, 7, 11, 15};
        int target = 9;
        System.out.println(new TwoSum().twoSum(nums, target));
    }
}
