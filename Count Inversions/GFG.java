class Solution {
    static int merge(int arr[] , int s , int e , int mid){
        int ll = mid - s + 1;
        int rl = e - mid;
        
        int lr[] = new int[ll];
        int rr[] = new int [rl];
        
        int k = s;
        for(int i = 0; i<ll; i++){
            lr[i] = arr[k];
            k++;
        }
        k = mid + 1;
        for(int j = 0; j<rl; j++){
            rr[j] = arr[k];
            k++;
        }
        int i = 0;
        int j = 0;
        k = s;
        int ic = 0;
        while( i < ll && j < rl){
            if(lr[i] <= rr[j]){
                           arr[k] = lr[i];
                           i++;
                           k++;
                       }
                       else{
                           arr[k] = rr[j];
                           j++;
                           k++;
                           
                           ic = ic + (ll - i);
            }
        }
        while( i < ll){
                    arr[k] = lr[i];
                       i++;
                       k++;
               }
               while( j < rl){
                            arr[k] = rr[j];
                              j++;
                              k++;
                      }
               return ic;
    }
    static int mergeSort(int arr[] , int s , int e){
        //b.c
        if(s > e){
            return 0;
        }
        if(s == e){
            return 0;
        }
        int mid = (s + e)/2;
     int li = mergeSort(arr , s , mid);
     int ri = mergeSort(arr , mid + 1 , e);
    int ii = merge(arr , s , e , mid);
        int tc = li + ri + ii;
        return tc;
        

    }
    public int inversionCount(int arr[]) {
       int s = 0;
       int e = arr.length - 1;
       int ans = mergeSort(arr , s , e);
       return ans;
    }
}
