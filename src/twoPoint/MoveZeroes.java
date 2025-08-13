package twoPoint;

/**
 * 283. 移动零
 * 已解答
 * 简单
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
 * <p>
 * 请注意 ，必须在不复制数组的情况下原地对数组进行操作。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: nums = [0,1,0,3,12]
 * 输出: [1,3,12,0,0]
 * 示例 2:
 * <p>
 * 输入: nums = [0]
 * 输出: [0]
 * [0,1,2,3,12]
 */
public class MoveZeroes {
    public void mymoveZeroes(int[] nums) {
        if (nums.length <= 1) {
            return;
        }
        int n = nums.length;
        int first = 0;

        while (first < n - 1) {
            int mid = nums[first];
            if (nums[first] == 0) {
                int second = first + 1;
                while (second < n - 1 && nums[second] == 0) {
                    second++;
                }
                nums[first] = nums[second];
                nums[second] = mid;
            }
            first++;


        }
    }

    /**
     * 思路：把不是0的都移动到一块儿，指针记录上次移动的位置
     * @param nums
     */
    public void moveZeroes(int[] nums) {
        if (nums.length <= 1) {
            return;
        }
        int n = nums.length;
        int writePoint = 0 ;
        for(int i = 0 ; i <n;i++){
            if(nums[i]!=0){
                nums[writePoint]= nums[i];
                writePoint++;
            }
        }
        for(int i = writePoint;i<n;i++){
            nums[i]=0;
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[]{0, 1, 2, 3, 12};
        new MoveZeroes().moveZeroes(nums);
        System.out.println(nums);
    }
}
