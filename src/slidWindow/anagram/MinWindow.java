package slidWindow.anagram;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 76. 最小覆盖子串
 * 困难
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个字符串 s 、一个字符串 t 。返回 s 中涵盖 t 所有字符的最小子串。如果 s 中不存在涵盖 t 所有字符的子串，则返回空字符串 "" 。
 * <p>
 * <p>
 * <p>
 * 注意：
 * <p>
 * 对于 t 中重复字符，我们寻找的子字符串中该字符数量必须不少于 t 中该字符数量。
 * 如果 s 中存在这样的子串，我们保证它是唯一的答案。
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：s = "ADOBECODEBANC", t = "ABC"
 * 输出："BANC"
 * 解释：最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。
 * 示例 2：
 * <p>
 * 输入：s = "a", t = "a"
 * 输出："a"
 * 解释：整个字符串 s 是最小覆盖子串。
 * 示例 3:
 * <p>
 * 输入: s = "a", t = "aa"
 * 输出: ""
 * 解释: t 中两个字符 'a' 均应包含在 s 的子串中，
 * 因此没有符合条件的子字符串，返回空字符串。
 * <p>
 * <p>
 * 提示：
 * <p>
 * m == s.length
 * n == t.length
 * 1 <= m, n <= 105
 * s 和 t 由英文字母组成
 * <p>
 * <p>
 * 进阶：你能设计一个在 o(m+n) 时间内解决此问题的算法吗？
 */
public class MinWindow {
    public String minWindow(String s, String t) {
        int[] arr = new int[65];
        for (int i = 0; i < t.length(); i++) {
            arr[t.charAt(i) - 'A']++;
        }

        int[] temp = new int[65];
        String subStr = "";
        int left = Integer.MAX_VALUE;
        int minSize = Integer.MAX_VALUE;
        Map<Integer, Integer> map = new HashMap<>();
        int windowSize = 0;
        for (int right = 0; right < s.length(); right++) {

            int ch = s.charAt(right) - 'A';
            if (arr[ch] != 0) {
                map.put(ch, right);
                if(temp[ch]>0){
                    left = right;
                    temp = new int[65];
                    temp[ch]++;
                }else{
                    temp[ch]++;
                    left = Math.min(left, right);
                }

            }
            if (Arrays.equals(temp, arr)) {
                windowSize = right - left;
                minSize = Math.min(windowSize, minSize);
                if (minSize == windowSize) {
                    subStr = s.substring(left, right + 1);
                }

                temp[s.charAt(left) - 'A']--;
                left = left + 1;
                while (!map.containsValue(left)) {
                    left++;
                }
            }

        }
        return subStr;

    }
//没解出来
    public static void main(String[] args) {
        String s = "ADOBECODEBANC", t = "ABC";
        System.out.println(new MinWindow().minWindow(s, t));
        s = "a"; t = "aa";
        System.out.println(new MinWindow().minWindow(s, t));
        s = "bdab";
        t = "ab";
        System.out.println(new MinWindow().minWindow(s, t));
    }
}
