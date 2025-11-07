/*import java.util.*;
class main{
    public static void main (String [] args)
    {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        char [] ch = name.toCharArray();
        Arrays.sort(ch);
        String sow = new String(ch);
        System.out.println(sow);
    }

}
*/
class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 9};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        System.out.println("Second largest: " + second);
    }
}
