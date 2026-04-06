

class FindElementInInfiniteArray{

    public FindElementInInfiniteArray (int[] arr,int target){
        

    }
    public static void main(String[] args){
        int [] arr = {1,2,3,4,5,6,7,8,9};
        int target=6;
        System.out.println(ans(arr,target));
    }
    public static int ans(int[] arr,int target){

        int start=0;
        int end=1;

        while(target>arr[end]){
            int newStart=end+1;
            end=end+(end-start+1)*2;
            start=newStart;
        }
        return binarySearch(arr,target,start,end);
    }

    public static int binarySearch(int[] arr,int target,int start,int end){
    
        while(start<=end){
            int mid=start + (end-start) /2;

            if(arr[mid]==target){
                return mid;
                
            }else if(arr[mid]>target){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return -1;
    }
}