package zuochengyun;

//重温二分查找法
public class Class031 {
    public static void binarySearch(int[] arr, int target) {
        int mid=arr.length/2;
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            if(arr[mid]==target){
                System.out.println(mid);
                break;
            }
            if(arr[mid]>target){
                right=mid-1;

            }
            if(arr[mid]<target){
                left=mid+1;
            }
            mid=left+(right-left)/2;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        binarySearch(arr,6);
    }
}
