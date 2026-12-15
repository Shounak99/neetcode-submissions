class Solution {
    public int[] sortArray(int[] nums) {
        if(nums.length==0||nums.length==1){
            return nums;
        }
        return mergeSort(nums,0,nums.length-1);
        

    }
    public int[] mergeSort(int[] nums, int start,int end){
        if(start==end){
            return new int[]{nums[start]};
        }

        int  mid=start+(end-start)/2;
        int[] arr1=mergeSort(nums,start,mid);
        int[] arr2=mergeSort(nums,mid+1,end);
        return merge(arr1,arr2);
    }
    public int[] merge(int[] arr1,int[] arr2){
        int[] finalArray=new int[arr1.length+arr2.length];
        int l1=0;
        int l2=0;
        int k=0;
        while(l1<arr1.length && l2<arr2.length){
            if(arr1[l1]<=arr2[l2]){
                finalArray[k++]=arr1[l1++];

            }
            else{
                finalArray[k++]=arr2[l2++];
            }

        }
        while(l1<arr1.length){
            finalArray[k++]=arr1[l1++];
        }
        while(l2<arr2.length){
            finalArray[k++]=arr2[l2++];
        }
        return finalArray;
    }
} 