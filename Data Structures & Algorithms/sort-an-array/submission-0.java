class Solution {

    public int prtistion(int arr[],int l,int h){
        int i = l;
        int j = h;
        int pivot = arr[l];

        while(i <= j){
            while(i<= h && arr[i] <= pivot){
                i++;
            }
            while(j>= l && arr[j] >  pivot){
                j--;
            }

            if(i <= j){
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
                i++;
                j--;
            }
        }
        int temp = arr[j];
        arr[j] = arr[l];
        arr[l] = temp;

        return j;
    }

    public void quikSort(int arr[],int l,int h){
        if(l < h){
            int j = prtistion(arr,l,h);
            quikSort(arr,l,j-1);
            quikSort(arr,j+1,h);
        }
    }
    public int[] sortArray(int[] nums) {
        quikSort(nums,0,nums.length - 1);
        return nums;
    }
}