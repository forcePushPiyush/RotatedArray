// User function Template for Java

class rotatedArray {
    static void reverse(int arr[],int s,int l){
        while(s<l){
            int temp=arr[l];
            arr[l]=arr[s];
            arr[s]=temp;
            l--;
            s++;
        }
    }
    static void rotateArr(int arr[], int d) {
        int n=arr.length;
        d=d%n;
        if(d==0)return;
        reverse(arr, 0, d-1);
        reverse(arr, d, n-1);
        reverse(arr, 0, n-1);
    }
}