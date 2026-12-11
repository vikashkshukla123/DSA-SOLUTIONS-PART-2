class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        Set<Integer>st1 = new HashSet<>();
        Set<Integer>st2 = new HashSet<>();
        Set<Integer>st3 = new HashSet<>();

        int n = nums1.length;
        for(int num : nums1){
            st1.add(num);
        }

        for(int num : nums2){
            st2.add(num);

            if(st1.contains(num) == true){
                st3.add(num);
            }
        }

        int totalTake = n;
        int take1 = Math.min(st1.size() - st3.size(), n/2);
        totalTake = totalTake - take1;

        int take2 = Math.min(st2.size() - st3.size(),n/2);

        totalTake = totalTake - take2;

        if(totalTake == 0) return (take1 + take2);

        int take3 = Math.min(st3.size(),totalTake);

        return (take1 + take2 + take3);


        
    }
}