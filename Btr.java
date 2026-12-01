public class Btr {

    // Array Backtraking
    public static void changeArr(int Arr[] , int i , int val){
        if(i==Arr.length){
            System.out.print("Before Backtraking = ");
            printArr(Arr);
            return ;
        }

        Arr[i] = val;
        changeArr(Arr, i+1, val+1);  // Recursive Call
        Arr[i] -= 2;                 // This is Backtraking Step
    }

    // Genrally Print Array 
    public static void printArr(int Arr[]){
        System.out.print("{");
        for(int i=0; i <Arr.length ; i++){
            if(i==Arr.length-1){
                System.out.print(Arr[i]);
            }else{
                System.out.print(Arr[i]+" , ");
            }
        }
        System.out.print("}");
    }

    // Find Subsets 
    public static void findSubsets(String Str , String ans , int i){
        if(i==Str.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            return ;
        }
        // Every Character has Two Choices
        findSubsets(Str, ans+Str.charAt(i), i+1); // Yes I want to be included 
        findSubsets(Str, ans, i+1);               // No I don,t want to be included
    }

    public static void findSubsets(String str, StringBuilder ans, int i) {

    if (i == str.length()) {
        if (ans.length() == 0) {
            System.out.println("null");
        } else {
            System.out.println(ans);
        }
        return;
    }

    // Don't include the current character
    findSubsets(str, ans, i + 1);

    // Include the current character
    ans.append(str.charAt(i));
    findSubsets(str, ans, i + 1);

    // Backtrack: remove the last added character
    ans.deleteCharAt(ans.length() - 1);
}
    public static void main(String[] args) {
        // // Backtraking Array
        // int Arr[] = new int[6];
        // changeArr(Arr, 0, 2);
        // System.out.println();
        // System.out.print("After  Backtraking = ");
        // printArr(Arr);

        // // find Subsets
        // findSubsets("abc", "", 0);
    }
}
