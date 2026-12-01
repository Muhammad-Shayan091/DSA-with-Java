public class Newp {
    public static void bubbleSort(int Arr[]){
        for(int si = 0 ; si < Arr.length-1 ; si++){
            for(int j = 0 ; j < Arr.length-1-si ; j++){
                if(Arr[j] > Arr[j+1]){
                    int temp = Arr[j];
                    Arr[j] = Arr[j+1];
                    Arr[j+1] = temp;
                }
            }
        }
        for(int i=0 ; i < Arr.length ; i++){
            System.out.print(Arr[i] + " ");
        }
        System.out.println();
    }

    public static void SelectionSort(int Arr[]){
        for(int i = 0 ; i< Arr.length ; i++){
            int minIdx = i;
            for(int j=i+1 ; j < Arr.length ; j++){
                if(Arr[j] < Arr[minIdx]){
                    minIdx = j;
                }
            }
            int temp = Arr[minIdx];
            Arr[minIdx] = Arr[i];
            Arr[i] = temp;
        }
        for(int i=0 ; i < Arr.length ; i++){
            System.out.print(Arr[i] + " ");
        }  
        System.out.println();
    }

    public static void InsertionSort(int Arr[]){
        for(int i=1 ; i< Arr.length ; i++){
            int curr = Arr[i];
            int prev = i-1;
            while (prev>=0 && Arr[prev] > curr) {
                Arr[prev+1] = Arr[prev];
                prev--;
            }
            Arr[prev+1] = curr;
        }
        for(int i=0 ; i < Arr.length ; i++){
            System.out.print(Arr[i] + " ");
        }
        System.out.println();
    }

    public static void countingSort(int Arr[]){
        int max = Integer.MIN_VALUE;
        for(int i=0 ; i< Arr.length ; i++){
            max = Math.max(max , Arr[i]);
        }

        int count[] = new int[max+1];
        for(int i=0 ; i< Arr.length ; i++){
            count[Arr[i]]++;
        }

        int curr = 0;
        for(int i = 0 ; i<count.length ; i++){
            while (count[i] > 0) {
                Arr[curr] = i;
                curr++;
                count[i]--;
            }
        }

        for(int i=0 ; i < Arr.length ; i++){
            System.out.print(Arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int Array[] = {10,9,8,7,6,5,4,3,2,1};
        // bubbleSort(Array);
        // SelectionSort(Array);
        // InsertionSort(Array);
        countingSort(Array);
        for(int i=0 ; i < Array.length ; i++){
            System.out.print(Array[i] + " ");
        }
    }
    
}


