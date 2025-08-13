package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 56. 合并区间
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
 * 输出：[[1,6],[8,10],[15,18]]
 * 解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
 * 示例 2：
 * <p>
 * 输入：intervals = [[1,4],[4,5]]
 * 输出：[[1,5]]
 * 解释：区间 [1,4] 和 [4,5] 可被视为重叠区间。
 */
public class Merge {
    public int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;
        }
        //先排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> newIntervals = new ArrayList<>();
        int start = intervals[0][0];
        int end = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] > end) {
                newIntervals.add(new int[]{start, end});
                start = intervals[i][0];
                end = intervals[i][1];
            }
            if (end <= intervals[i][1]) {
                start = Math.min(start, intervals[i][0]);
                end = Math.max(end, intervals[i][1]);

            }
            if (i == intervals.length - 1) {
                newIntervals.add(new int[]{start, end});
            }
        }
        int[][] result = new int[newIntervals.size()][2];
        for (int i = 0; i < newIntervals.size(); i++) {
            result[i] = newIntervals.get(i);
        }
        return result;

    }

    public static void main(String[] args) {
//       int[][] intervals = {{1,3},{2,6}, {8,10},{15,18}};
//        System.out.println(new Merge().merge(intervals));
        int[][] intervals2 = {{1, 4}, {4, 5}};
        System.out.println(new Merge().merge(intervals2));
    }
}
