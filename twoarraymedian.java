   class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int[] mergedarr = new int [nums1.length + nums2.length];
        int index =0;
        for(int i =0;i<=nums1.length-1;i++){
            mergedarr[index++] = nums1[i];
        }
        for(int j=0;j<=nums2.length-1;j++){
            mergedarr[index++] = nums2[j];
        }
        Arrays.sort(mergedarr);
        int n = mergedarr.length;

        if(n%2==1){
            return mergedarr[n/2];
        }
        else{
            double midd1 = mergedarr[(n/2)-1];
            double midd2 = mergedarr[n/2];
            return (midd1+midd2) / 2.0;
        }
    }
}