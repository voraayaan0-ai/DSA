class Solution {
    public void quickSort(int[] arr, int low, int high) {
       int s = low;
       int e = high;
       if(s >= e){
           return;
       }
       //partitioning
       int pi = partition(arr , s , e);
       //left part
       quickSort(arr , s , pi - 1);
       //right part 
      quickSort(arr , pi + 1 , e);

       
    }

    private int partition(int[] arr, int low, int high) {
        // code here
         int s = low;
       int e = high;
       int pe = arr[s];
       // correct position
       int count = 0;
       for(int i = s + 1; i<=e; i++){
           if(arr[i] <= pe){
               count++;
           }
       }
       //cp
       int cp = s + count;
       int temp = arr[cp];
       arr[cp] = arr[s];
       arr[s] = temp;
       //left right ka logic
       int i = s;
       int j = e;
       while(i < cp && j > cp){
           //left part
           while(arr[i] <= pe){
               i++;
           }
           //right part 
           while(arr[j] > pe){
               j--;
           }
           if(i < cp && j > cp){
                temp = arr[i];
               arr[i] = arr[j];
               arr[j] = temp;
               i++;
               j--;
               
           }
       }
       return cp;
       
    }
}
