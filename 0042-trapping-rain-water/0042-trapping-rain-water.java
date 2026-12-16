// Key concept: Water stored at any index = min(maxLeft, maxRight) - height[i]
class Solution {
    public int trap(int[] height) {
        int first = 0;
        int last = height.length - 1;
        int leftMax=0;
        int rightMax=0;
        int water=0;

        while(first < last){
            if(height[first] < height[last]){
                if(height[first] >= leftMax){
                    leftMax = height[first];
                }
                else{
                    water += leftMax - height[first];
                }
                first++;
            }
            else{
                if(height[last] >= rightMax){
                    rightMax = height[last];
                }
                else{
                    water += rightMax - height[last];
                }
                last--;
            }
        }
        return water;
    }
}
