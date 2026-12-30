class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length == 0) {
            int len = nums2.length;
            return len % 2 == 0 ? (nums2[len/2] + nums2[len/2-1]) / 2.0 : nums2[len/2];
        }
        if (nums2.length == 0) {
            int len = nums1.length;
            return len % 2 == 0 ? (nums1[len/2] + nums1[len/2-1]) / 2.0 : nums1[len/2];
        }

        int length = nums1.length + nums2.length;
        int maxIndex = length / 2 - 1;

        if (length % 2 == 1) {
            if (nums1[nums1.length - 1] <= nums2[0]) {
                if (maxIndex > nums1.length - 1) return nums2[maxIndex - nums1.length + 1];
                else return nums1[maxIndex + 1];
            }
             if (nums2[nums2.length - 1] <= nums1[0]) {
                if (maxIndex > nums2.length - 1) return nums1[maxIndex - nums2.length + 1];
                else return nums2[maxIndex + 1];
            }

            int idx = findIndex(nums1, nums2);
System.out.println("testB " + nums1[idx] + " " + nums2[maxIndex-idx]);
            if (nums1[idx] <= nums2[maxIndex - idx] && (maxIndex - idx == 0 || nums2[maxIndex - idx - 1] <= nums1[idx])) {
                System.out.println("testC");
                if (nums2[maxIndex - idx] <= nums1[idx+1]) {
                    return nums2[maxIndex - idx];
                } 
                else {
                    return nums1[idx+1];
                }
            }   
            idx = findIndex(nums2, nums1); 
    System.out.println("testD " + nums2[idx] + " " + nums1[maxIndex-idx]);
            if (nums1[maxIndex - idx] <= nums2[idx+1]) {
                return nums1[maxIndex - idx];
            } 
            else {
                return nums2[idx+1];
            }    
        }

        if (nums1[nums1.length - 1] <= nums2[0]) {
            if (maxIndex == nums1.length - 1) {
                return (nums1[nums1.length - 1] + nums2[0]) / 2.0;
            }
            if (maxIndex > nums1.length - 1) {
                return (nums2[maxIndex - nums1.length] + nums2[maxIndex - nums1.length + 1]) / 2.0;
            }
            return (nums1[maxIndex] + nums1[maxIndex + 1]) / 2.0;
        }
        if (nums2[nums2.length - 1] <= nums1[0]) {
            if (maxIndex == nums2.length - 1) {
                return (nums2[nums2.length - 1] + nums1[0]) / 2.0;
            }
            if (maxIndex > nums2.length - 1) {
                return (nums1[maxIndex - nums2.length] + nums1[maxIndex - nums2.length + 1]) / 2.0;
            }
            return (nums2[maxIndex] + nums2[maxIndex + 1]) / 2.0;
        }

        int idx = findIndex(nums1, nums2);
System.out.println(idx);
System.out.println("testA " + nums1[idx] + " " + nums2[maxIndex-idx]);
        if (nums1[idx] <= nums2[maxIndex - idx] && 
                    (maxIndex - idx == 0 || nums2[maxIndex - idx - 1] <= nums1[idx])) {
            if (idx+1 == nums1.length || nums2[maxIndex - idx] <= nums1[idx+1]) {
                return (nums1[idx] + nums2[maxIndex - idx]) / 2.0;
            } 
            else if (nums2[maxIndex - idx] > nums1[idx+1]) {
                return (nums1[idx] + nums2[idx+1]) / 2.0;
            }
        }
        idx = findIndex(nums2, nums1);
System.out.println("testC " + nums1[idx] + " " + nums2[maxIndex-idx]);
System.out.println(idx);
        if (idx+1 == nums2.length || nums1[maxIndex - idx] <= nums2[idx+1]) {
            return (nums2[idx] + nums1[maxIndex - idx]) / 2.0;
        }
        return (nums2[idx] + nums2[idx+1]) / 2.0;
    }

    public int findIndex(int[] nums1, int[] nums2) {
        int maxIndex = (nums1.length + nums2.length) / 2 - 1;
       // int minIndex = Math.min(nums2.length - nums1.length - 1, nums1.length-1);
        int left = 0, right = Math.min(maxIndex, nums1.length-1);

        while(left < right) {
            int mid = (left + right) / 2 + 1;

            int val = nums2[maxIndex - mid];
   // System.out.println(left + " " + right + " " + nums1[mid]); 
            if (val >= nums1[mid]) left = mid;
            else right = mid - 1;
        }
        return left;
    }
}
