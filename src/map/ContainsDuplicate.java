package map;

import java.util.HashSet;
import java.util.Set;

/**
 *
 代码
 测试用例
 测试结果
 测试结果
 217. 存在重复元素
 简单
 相关标签
 premium lock icon
 相关企业
 给你一个整数数组 nums 。如果任一值在数组中出现 至少两次 ，返回 true ；如果数组中每个元素互不相同，返回 false 。


 示例 1：

 输入：nums = [1,2,3,1]

 输出：true

 解释：

 元素 1 在下标 0 和 3 出现。

 示例 2：

 输入：nums = [1,2,3,4]

 输出：false

 解释：

 所有元素都不同。

 示例 3：

 输入：nums = [1,1,1,3,3,4,3,2,4,2]

 输出：true
 */
public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i = 0 ; i < nums.length;i ++){
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3,1};
        System.out.println(new ContainsDuplicate().containsDuplicate(nums));
        nums = new int[]{1,1,1,3,3,4,3,2,4,2};
        System.out.println(new ContainsDuplicate().containsDuplicate(nums));
        nums = new int[]{1,2,3,4};
        System.out.println(new ContainsDuplicate().containsDuplicate(nums));
    }
}
