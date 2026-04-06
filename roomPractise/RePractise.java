public class RePractise{
    public static void removeElements(int[] arr,int value){
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=value){
                arr[j]=arr[i];
                j++;
            }
            
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println(j);
    }
    public static void removeDuplicate(int[] arr){
        int count =0;
        /*int k=0;
        for(int i=1;i<arr.length;i++){
            if(arr[k]!=arr[i]){
                k++;
                arr[k]=arr[i];
                
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }*/
       for (int i = 0; i < arr.length; i++) {
           for (int j = i+1; j < arr.length-count; j++) {
               if(arr[i]==arr[j]){
                    for(int k=j;k<arr.length-1;k++){
                        arr[k]=arr[k+1];
                        
                    }
                    j--;
                    count++;
               }
            
           }
       }
       for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

    }
    public static void skip(int[] arr,int k){
        int[] arr2=new int[arr.length];
        for(int i=0;i<k;i++){
            arr2[2*i]=arr[i];
            arr2[2*i+1]=arr[i+k];
        }
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i]+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        //removeDuplicate(arr );
        skip(arr, 3);
    }
    public static void maxSubArray(int[] arr){
        int maxSum=arr[0];
        int curSum=0;
        

        for(int R=0;R<arr.length;R++){
           if(curSum<0){
            curSum=0;
           }
        }
    }
}