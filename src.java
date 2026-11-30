import java.util.*;
import java.lang.*;
import java.io.*;

class Sort
{
    public static int[] bubble(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
           
        }
        return arr;
    }
    public static void display(int[] arr)
    {
        for(int a : arr)
        {
            System.out.print(" "+a);
        }
        System.out.println("\n");
    }
    public static String[] bubble(String[] arr)
    {
       
        for(int i=0;i<arr.length;i++)
        {
            boolean swap = false;
            for(int j=0;j<arr.length-i-1;j++)
            {
                int k=0;
                while(Sort.Tolower(arr[j].charAt(k))==Sort.Tolower(arr[j+1].charAt(k)))
                {
                    k++;
                }
                if(Sort.Tolower(arr[j].charAt(k))>Sort.Tolower(arr[j+1].charAt(k)))
                {
                    String temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap = true;
                }
            }
            if(swap==false)
            {
                break;
             }
        }
        return arr;
    }
    public static void display(String[] arr)
    {
        for(String a : arr)
        {
            System.out.print(" "+a);
        }
        System.out.println("\n");
    }
    public static char Tolower(char value)
    {
        if(value>=65 && value <= 90)
        {
            return (char)(value+32);
        }
        return value;
    }
    public static char Toupper(char value)
    {
        if(value>=97 && value <= 122)
        {
            return (char)(value-32);
        }
        return value;
    }
    public static int[] selection(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int min = arr[i];
            int loc = i;
            for(int j=i+1;j>arr.length;j++)
            {
                if(min>arr[j])
                {
                    min = arr[j];
                    loc = j;
                }
            }
            if(loc!=i)
            {
                arr[loc] = arr[i];
                arr[i] = min;
            }
        }
        return arr;
    }
    public static int[] insertation(int[] arr)
    {
        for(int i=1;i<arr.length;i++)
        {
            int value = arr[i];
            int j = i-1;
            while(j>=0 && value < arr[j])
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = value;
        }
        return arr;
    }
}

class Codechef
{
    public static void main(String[] args) {
        // Sort.display(new int[]{6,5,3,1,8,7,2,4});
        // Sort.display(Sort.bubble(new int[]{6,5,3,1,8,7,2,4}));
        // String[] name = new String[]{"Hamza","Ali","Sharaheel","Maryam","Abid","abdul Ahad","Abdul Samad","Abdul Basit"};
        // Sort.display(Sort.bubble(name));
       
        Sort.display(new int[]{6,5,3,1,8,7,2,4});
        Sort.display(Sort.bubble(new int[]{6,5,3,1,8,7,2,4}));
        Sort.display(new int[]{6,5,3,1,8,7,2,4});
        Sort.display(Sort.insertation(new int[]{6,5,3,1,8,7,2,4}));
    }
}