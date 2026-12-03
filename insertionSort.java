import java.util.*;
import java.lang.*;
import java.io.*;

class Sort {

    //Display Methods -------------------------------------------------------------------------------------
    public static void display(int[] arr) {
        for (int a : arr) {
            System.out.print("[ " + a + " ]");
        }
        System.out.println();
    }
    public static void display(String[] arr) {
        for (String a : arr) {
            System.out.print("[ " + a + " ]");
        }
        System.out.println();
    }
    /*
    Standard Method Overloading using same method with different data types and same logic to print array
    Before Sorting and after sorting
    */
    //------------------------------------------------------------------------------------------------

    //Casing Using ASCII----------------------------------------------------------------------------------
    public static char toLower(char value) {
        if (value >= 65 && value <= 90) {
            return (char)(value + 32);
        }
        return value;
    }
    public static char toUpper(char value) {
        if (value >= 97 && value <= 122) {
            return (char)(value - 32);
        }
        return value;
    }
    //-------------------------------------------------------------------------------------------------------------


    public static int[] insertion(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int value = arr[i];
            int j = i - 1;
            while (j >= 0 && value < arr[j]) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = value;
        }
        return arr;
    }

     public static int compare(String a, String b) {
        int k = 0;

        while(k < a.length() && k < b.length()) {
            char c1 = Sort.toLower(a.charAt(k));
            char c2 = Sort.toLower(b.charAt(k));
            if(c1 != c2) {
                return c1 - c2;
            }
            k++;
        }
        return a.length() - b.length(); // shorter string comes first
    }

    public static String[] insertation(String[] arr)
    {
        for(int i=1;i<arr.length;i++)
        {
            String value = arr[i];
            int j = i-1;
            while(j>=0 && Sort.compare(value, arr[j]) < 0)
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = value;
        }
        return arr;
    }

}

class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{3,4,8,6,55,1,34,433,2};
        Sort.insertion(nums);
        Sort.display(nums);

        String[] names = new String[]{"amnAs", "ahMED", "sAra", "kHADIJA", "mARIA", "HumNA"};
        Sort.insertation(names);
        Sort.display(names);
    }
}