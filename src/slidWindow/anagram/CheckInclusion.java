package slidWindow.anagram;

import java.util.Arrays;

/**
 * 567. 字符串的排列
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你两个字符串 s1 和 s2 ，写一个函数来判断 s2 是否包含 s1 的 排列。如果是，返回 true ；否则，返回 false 。
 * <p>
 * 换句话说，s1 的排列之一是 s2 的 子串 。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：s1 = "ab" s2 = "eidbaooo"
 * 输出：true
 * 解释：s2 包含 s1 的排列之一 ("ba").
 * 示例 2：
 * <p>
 * 输入：s1= "ab" s2 = "eidboaoo"
 * 输出：false
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= s1.length, s2.length <= 104
 * s1 和 s2 仅包含小写字母
 */
public class CheckInclusion {
    public boolean checkInclusion(String s1, String s2) {
        int windowSize = s1.length();
        int[] window = new int[26];
        for (int i = 0; i < windowSize; i++) {
            window[s1.charAt(i) - 'a']++;
        }
        int[] sub = new int[26];
        for (int i = 0; i < s2.length(); i++) {
            if (i >= windowSize) {
                sub[s2.charAt(i - windowSize)-'a']--;
            }
            sub[s2.charAt(i)-'a']++;
            if (Arrays.equals(window, sub)) {
                return true;
            }

        }
        return false;
    }

    public static void main(String[] args) {
        String s1 = "ab", s2 = "eidbaooo";
        System.out.println(new CheckInclusion().checkInclusion(s1,s2));
        s1= "ab" ;
        s2 = "eidboaoo";
        System.out.println(new CheckInclusion().checkInclusion(s1,s2));

        s1= "adc" ;
        s2 = "dcda";
        System.out.println(new CheckInclusion().checkInclusion(s1,s2));

    }
}
