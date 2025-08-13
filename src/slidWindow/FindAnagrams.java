package slidWindow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 438. 找到字符串中所有字母异位词
 * 已解答
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: s = "cbaebabacd", p = "abc"
 * 输出: [0,6]
 * 解释:
 * 起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
 * 起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
 * 示例 2:
 * <p>
 * 输入: s = "abab", p = "ab"
 * 输出: [0,1,2]
 * 解释:
 * 起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。
 * 起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。
 * 起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。
 */
public class FindAnagrams {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int[] pArr = new int[26];
        int[] sArr = new int[26];
        int windowSize = p.length();
        for (int i = 0; i < p.length(); i++) {
            pArr[p.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (i >= windowSize) {
                sArr[s.charAt(i - windowSize) - 'a']--;
            }
            int element = s.charAt(i) - 'a';
            sArr[element]++;

            if (Arrays.equals(pArr,sArr)) {
                result.add(i+1 - windowSize);
            }

        }
        return result;
    }

    public static void main(String[] args) {
        String s = "cbaebabacd", p = "abc";
//        System.out.println(new FindAnagrams().findAnagrams(s,p));
         s = "abab";
        p = "ab";
        System.out.println(new FindAnagrams().findAnagrams(s,p));
    }
}
