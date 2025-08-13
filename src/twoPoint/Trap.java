package twoPoint;

/**
 * 42. 接雨水
 * 已解答
 * 困难
 * 相关标签
 * premium lock icon
 * 相关企业
 * 给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * <p>
 * <p>
 * 输入：height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * 输出：6
 * 解释：上面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）。
 * 示例 2：
 * <p>
 * 输入：height = [4,2,0,3,2,5]
 * 输出：9
 */
public class Trap {
    /**
     * 先暴力解法
     * 把当前循环的i作为底部，找i左边最高的柱子，和i右边最高的柱子，相当于把i左右最高的柱子移动到i左边一个和右边一个，这样就能算出来i这个凹槽的水量
     *
     * @param height
     * @return
     */
    public int violenceTrap(int[] height) {
        int area = 0;
        for (int i = 0; i < height.length; i++) {
            //假设当前的i是凹槽底部，像左右扩张找左右最高的柱子
            int maxL = 0;
            for (int j = i; j > 0; j--) {
                maxL = Math.max(maxL, height[j]);
            }

            int maxR = 0;
            for (int k = i; k < height.length; k++) {
                maxR = Math.max(maxR, height[k]);
            }
            area += Math.min(maxR, maxL) - height[i];
        }
        return area;
    }



    public static void main(String[] args) {
        int[] height = new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(new Trap().violenceTrap(height));
    }
}
