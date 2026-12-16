import java.util.*;

class Solution{
    public int maxArea(int[] height){
        int first = 0;
        int last = height.length - 1;
        int result = 0;

        while(first < last){
            int small = Math.min(height[first], height[last]);
            int area = (last - first)* small;
            result = Math.max(result, area);

            if(height[first] < height[last]){
                first++;
            }
            else{
                last--;
            }
        }
        return result;
    }
}