import java.util.*;
import java.lang.*;
import java.io.*;

class Sort {

    //Bubble Sort for int --------------------------------------------------------------------------
    public static void display(int[] arr) {
        for (int a : arr) {
            System.out.print("[ " + a + " ]");
        }
        System.out.println();
    }
    public static int[] bubble(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    //---------------------------------------------------------------------------------------------

    //Bubble Sort for String ---------------------------------------------------------------------
    public static String[] bubble(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            boolean swap = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                int k = 0;
                while (Sort.Tolower(arr[j].charAt(k)) == Sort.Tolower(arr[j+1].charAt(k))) {
                    k++;
                }
                if (Sort.Tolower(arr[j].charAt(k)) > Sort.Tolower(arr[j+1].charAt(k))) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap = true;
                }
            }
            if (swap == false) {
                break;
            }
        }
        return arr;
    }
    public static char Tolower(char value) {
        if (value >= 65 && value <= 90) {
            return (char)(value + 32);
        }
        return value;
    }
    public static char Toupper(char value) {
        if (value >= 97 && value <= 122) {
            return (char)(value -  32);
        }
        return value;
    }
    public static void display(String[] arr) {
        for (String a : arr) {
            System.out.print("[ " + a + " ]");
        }
        System.out.println();
    }
    //----------------------------------------------------------------------------------------------------
}

class Main {
    public static void main(String[] args) {
        String[] name = new String[]{"Amna", "Ayan", "Ahmed", "Arman", "Anas", "Maryam", "Batool"};
        Sort.display(name);
        Sort.bubble(name);
        Sort.display(name);
        int[] nums = new int[]{334,66,73,24566,54,22,13,1};
        Sort.display(nums);
        Sort.bubble(nums);
        Sort.display(nums);
        String[] a = new String[]{"Aneksdma", "NDJNsjd", "PnejwIHD", "XNSN","Bdsbcs","QWW", "CJKSJ"};
        Sort.bubble(a);
        Sort.display(a);
    }
}