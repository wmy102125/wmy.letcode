package slidWindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 3. 无重复字符的最长子串
 * 已解答
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给定一个字符串 s ，请你找出其中不含有重复字符的 最长 子串 的长度。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: s = "abcabcbb"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
 * 示例 2:
 * <p>
 * 输入: s = "bbbbb"
 * 输出: 1
 * 解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
 * 示例 3:
 * <p>
 * 输入: s = "pwwkew"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
 * 请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。
 */
//左右指针是窗口（窗口中是元素开始到结束），窗口的left指针，保留最大的那个
public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxSize = 0;
        int left = 0;
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                left = Math.max(map.get(s.charAt(i)) + 1, left);
            }
            map.put(s.charAt(i), i);
            maxSize = Math.max(maxSize, i - left + 1);

        }
        return maxSize;

    }

    public static void main(String[] args) {
        String s = "abcabcbb";
//        System.out.println(new LengthOfLongestSubstring().lengthOfLongestSubstring(s));
//        s = "bbbbb";
//        System.out.println(new LengthOfLongestSubstring().lengthOfLongestSubstring(s));
//        s = "pwwkew";
//        System.out.println(new LengthOfLongestSubstring().lengthOfLongestSubstring(s));
//        s = " ";
//        System.out.println(new LengthOfLongestSubstring().lengthOfLongestSubstring(s));
        s = "aabaab!bb";
        System.out.println(new LengthOfLongestSubstring().lengthOfLongestSubstring(s));

    }
}
