class binary{
        public int binarysearch(int arr[], int target){
            int low=0;
            int n=arr.length;
            int high=n-1;
            while(low<=high){
                int mid=(low+high)/2;
                if(arr[mid]==target){
                    return mid;
                }else if(arr[mid]>target){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }
            return -1;
        }
        public int randomanswer(){
            return 1;
        }
        public int secondpullrequest(){
            return 5;
        }
     public static  void main(String args[]){
        System.out.println(" hi good morning everyone");
        int[] arr={1,2,3,4,5};
        int target=5;
        binary b= new binary();
        System.out.println(b.binarysearch(arr,target));
        System.out.println(b.binarysearch(arr,10));
        System.out.println(b.binarysearch(arr,1));
        System.out.println(b.binarysearch(arr,12));
     }
}