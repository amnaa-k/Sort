class Sort {

    public static int[] selection(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int min = arr[i];
            int loc = i;                                  // FIX: was 1
            for (int j = i + 1; j < arr.length; j++) {    // FIX: was j > arr.length
                if (min > arr[j]) {
                    min = arr[j];
                    loc = j;
                }
            }
            if (loc != i) {
                arr[loc] = arr[i];
                arr[i] = min;
            }
        }
        return arr;
    }

    public static void display(int[] arr) {
        for (int a : arr) {
            System.out.print("[ " + a + " ] ");
        }
        System.out.println();
    }

    public static void display(String[] arr) {
        for (String a : arr) {
            System.out.print("[ " + a + " ] ");
        }
        System.out.println();
    }

    public static char toLower(char value) {
        if (value >= 65 && value <= 90) {
            return (char) (value + 32);
        }
        return value;
    }

    public static char toUpper(char value) {
        if (value >= 97 && value <= 122) {
            return (char) (value - 32);
        }
        return value;
    }

    public static int compare(String a, String b) {
        int k = 0;

        while (k < a.length() && k < b.length()) {
            char c1 = Sort.toLower(a.charAt(k));
            char c2 = Sort.toLower(b.charAt(k));
            if (c1 != c2) {
                return c1 - c2;
            }
            k++;
        }
        return a.length() - b.length(); // shorter string comes first
    }

    public static String[] selection(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            String min = arr[i];
            int loc = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (compare(arr[j], min) < 0) {          // FIX: use compare
                    min = arr[j];
                    loc = j;
                }
            }
            if (loc != i) {
                arr[loc] = arr[i];
                arr[i] = min;
            }
        }
        return arr;
    }
}

class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{324, 54, 5, 87, 53, 2, 3, 65, 63, 2};
        Sort.display(Sort.selection(nums));
        String[] a = new String[]{"SWES", "WTUYSSH", "SSKSK", "APAKA", "WWIWJ", "CNKNC"};
        Sort.display(Sort.selection(a));
    }
}