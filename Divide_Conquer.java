import java.lang.reflect.Array;

public class Divide_Conquer {

    public static int search_IRSA(int Arr[] , int target , int si , int ei){
        if(si > ei){
            return -1;
        }

        int mid = si + (ei - si)/2;

        if(Arr[mid] == target){
            return mid;
        }

        if(Arr[si] <= Arr[mid]){
            if(Arr[si] <= target && Arr[mid]>= target){
                return search_IRSA(Arr, target, si, mid-1);
            }else{
                return search_IRSA(Arr, target, mid+1, ei);
            }
        }else{
            if(Arr[mid] <= target && Arr[ei] >= target){
                return search_IRSA(Arr, target, mid+1, ei);
            }else{
                return search_IRSA(Arr, target, si, mid-1);
            }
        }
    }
    // public static void mergSort(int arr[] , int si , int ei){
    //     if(si>=ei){
    //         return ;
    //     }
    //     int mid = si + (ei-si)/2;
    //     mergSort(arr, si, mid);
    //     mergSort(arr, mid+1, ei);
    //     merge(arr, si, mid, ei);
    // }
    // public static void merge(int arr[] , int si , int mid , int ei){
    //     int temp[] = new int[ei - si + 1];
    //     int i = si;    // for left side
    //     int j = mid+1; // for right side
    //     int k = 0;
    //     while (i<=mid && j<=ei) {
    //         if(arr[i]<arr[j]){
    //             temp[k++] = arr[i++];
    //         }else{
    //             temp[k++] = arr[j++];
    //         }
    //     }

    //     while (i<=mid) {
    //         temp[k++] = arr[i++];
    //     }

    //     while (j<=ei) {
    //         temp[k++] = arr[j++];
    //     }

    //     for(k=0 , i = si ; k < temp.length ; k++ , i++){
    //         arr[i] = temp[k];
    //     }
    // }

public static void mergSort(String arr[], int si, int ei) {

    if (si >= ei) {
        return;
    }

    int mid = si + (ei - si) / 2;

    mergSort(arr, si, mid);
    mergSort(arr, mid + 1, ei);

    merge(arr, si, mid, ei);
}

public static void merge(String arr[], int si, int mid, int ei) {

    String temp[] = new String[ei - si + 1];

    int i = si;
    int j = mid + 1;
    int k = 0;

    while (i <= mid && j <= ei) {

        if (arr[i].compareTo(arr[j]) < 0) {
            temp[k++] = arr[i++];
        } else {
            temp[k++] = arr[j++];
        }
    }

    while (i <= mid) {
        temp[k++] = arr[i++];
    }

    while (j <= ei) {
        temp[k++] = arr[j++];
    }

    for (k = 0, i = si; k < temp.length; k++, i++) {
        arr[i] = temp[k];
    }
}

    public static void QuickSort(int Arr[] , int si , int ei){
        if (si >= ei) {
            return ;
        }

        int Pidx = Partition(Arr , si , ei);
        QuickSort(Arr, si , Pidx-1);
        QuickSort(Arr, Pidx+1 , ei);
    }
    public static int Partition(int Arr[] , int si , int ei){ 
        int pivot = Arr[ei];
        int i = si-1;
        for(int j = si ; j<ei ; j++){
            if(Arr[j] < pivot){
                i++;
                int temp = Arr[j];
                Arr[j] = Arr[i];
                Arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        Arr[ei] = Arr[i];
        Arr[i] = temp;
        return i;
    }

    public static int Maj_element(int arr[]){
        int count = 1;
        int res = 0;
        for(int i=1 ; i<arr.length ; i++){
            if(arr[i]==arr[res]){
                count++;
            }else{
                count--;
                if(count==0){
                    res=i;
                    count=1;
                }
            }
        }
        return arr[res];
    }

    public static int inversion_Count(int Arr[] , int si , int ei){
        if(si>=ei){
            return 0;
        }

        int mid = si + (ei-si)/2;
        int left = inversion_Count(Arr, si, mid);
        int right = inversion_Count(Arr, mid+1, ei);
        int cross = merge_Cross(Arr,si ,mid ,ei);
        return left + right + cross;
    }

    public static int merge_Cross(int Arr[] , int si , int mid , int ei){
        int temp[] = new int[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;
        int count = 0;

        while (i<=mid && j<=ei) {
            if(Arr[i] > Arr[j]){
                count += mid-i+1;
                temp[k++] = Arr[j++];
            }else{
                temp[k++] = Arr[i++];
            }
        }

        while (i<=mid) {
                temp[k++] = Arr[i++];
        }

        while (j<=ei) {
                temp[k++] = Arr[j++];
        }

        for(i=si , k = 0 ; k< temp.length ; k++ , i++){
            Arr[i] = temp[k];
        }

        return count;

    }
    public static void main(String args[]){
        int Array[] = {4,5,6,0,1,2,3};
        // mergSort(Array, 0, Array.length-1);
        // QuickSort(Array, 0, Array.length-1);
        // System.out.print("Sorted Array = { ");
        // for(int i = 0 ; i < Array.length ; i++){
        //     System.err.print(Array[i] +" ");
        // }
        // System.out.print("}");
        // int tar_Idx = search_IRSA(Array, 1, 0, Array.length-1);
        // System.out.println("Target Index : " + tar_Idx);
        // // Question 1 : Sort an Array of Strings 
        // String arr[] = { "sun", "earth", "mars", "mercury" };
        // mergSort(arr, 0, arr.length-1);
        // for(int i = 0 ; i < arr.length ; i++){
        //     System.err.print(arr[i] +" ");
        // }

        // // Question : 2 Majority Element 
        // int nums[] = {1,2,2,3,1,1,2,1,1};
        // int Majority_element = Maj_element(nums);
        // System.out.println("Majority Element in Array Is : "+Majority_element);

        // Question : 3 Inversion Problem 
        for(int i = 0 ; i < Array.length ; i++){
            for(int j = i+1 ; j< Array.length ; j++){
                if(Array[i]>Array[j]){
                    System.out.println("("+Array[i]+","+Array[j]+")");
                }
            }
        }

        // Question : 3 Inversion Problem by Recursion 
        int Total_Inversions = inversion_Count(Array, 0, Array.length-1);
        System.out.println("Total Inversions : "+Total_Inversions);


    }
}
