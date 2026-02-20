class smin_smax {
    public static int[] sminmax(int[] arr,int n)
    {
        int max=arr[0];
        int min=arr[0];
         for(int i=1;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        int smin=arr[0];
        int smax=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>smax && arr[i]<max){
                smax=arr[i];
            }
            if(arr[i]<smin && arr[i]>min){
                smin=arr[i];
            }
        }
        return new int[]{smin,smax};
    }
    public static void main(String[] args) {
        int[] arr={3,1,4,22,55,59,66,66};
        int n=arr.length;
        int[] result=sminmax(arr,n);
        System.out.println("Second Minimum: "+result[0]);
        System.out.println("Second Maximum: "+result[1]);
    }
}
