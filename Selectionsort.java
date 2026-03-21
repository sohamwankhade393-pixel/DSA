public class Selectionsort {

    public static void selectionSort(int arr[]){
        for(int i =0; i < arr.length-1;i++){
            int minpos = i;
            int le = arr.length;
            for(int j= i+1; j<le; j++){
                if(arr[minpos]> arr[j]){
                    minpos = j;
                }
            }
            //swap

            int temp = arr[minpos];
            arr[minpos]= arr[i];
            arr[i]= temp;
        }

    }
     public static void printArr(int arr[]){
        for(int i= 0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        int arr[] ={3,5,3,3,5};
        selectionSort(arr);
        printArr(arr);
        
    }
}

//output 3 3 3 5 5
