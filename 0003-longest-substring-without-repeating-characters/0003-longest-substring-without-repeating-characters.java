
// class Solution {
//     public int lengthOfLongestSubstring(String s) {

//         HashSet<Character> set = new HashSet<>();

//         int left = 0;
//         int maxLength = 0;

//         for (int right = 0; right < s.length(); right++) {

//             while (set.contains(s.charAt(right))) {
//                 set.remove(s.charAt(left));
//                 left++;
//             }

//             set.add(s.charAt(right));

//             maxLength = Math.max(maxLength, right - left + 1);
//         }

//         return maxLength;
//     }
// }

class Solution {
    public int lengthOfLongestSubstring(String s) {
        boolean[] arr = new boolean[128];
        int maxLen = 0, r = 0, l = 0;

        while (r < s.length()) {
            if (!arr[s.charAt(r)]) {
                arr[s.charAt(r)] = true;
                maxLen = Math.max(maxLen, r - l + 1);
                r++;
            } else {
                arr[s.charAt(l)] = false;
                l++;
            }
        }
        return maxLen;
    }
}