
 
class Solution {
    public static void main(String[] args) {
        int[] mountainArr={1,4,5,3,2,1};
        int target=3;
        int peak = peak(mountainArr);
    
        int ans= orderAgnoisticBinarySearch(mountainArr,target,0,peak);
        if(ans!=-1){
            System.out.println(ans);
        }
           System.out.println(orderAgnoisticBinarySearch(mountainArr, target, peak+1, mountainArr.length-1));
        

    }

    public static int peak(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            int mid = start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end=mid;
            }else{
                start=mid+1;
            }


        }
        return start;
    }
    public static int orderAgnoisticBinarySearch(int[] arr,int target,int start,int end){

        boolean isAscending=arr[start]<arr[end];

        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]==target){
                return mid;
            }else{
                if(isAscending){
                    if(arr[mid]>target){
                        end=mid-1;
                    }else{
                        start=mid+1;
                    }
                }else{
                    if(arr[mid]<target){
                        end=mid-1;
                    }else{
                        start=mid+1;
                    }
                }
            }
        }
        return -1;
    }
}