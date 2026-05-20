import java.util.Scanner;
import java.util.Arrays;
class AnagramCheck{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first string:");
        String s1=sc.nextLine();
        System.out.println("enter a second string:");
        String s2=sc.nextLine();
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        char[] a1=s1.toCharArray();
        char[] a2=s2.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(Arrays.equals(a1,a2)){
            System.out.println("anagram");
        }
        else{
            System.out.println("not anagram");
        }
    }
}