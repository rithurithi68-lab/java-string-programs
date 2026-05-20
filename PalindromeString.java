import java.util.Scanner;
class PalindromeString{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
        String str=sc.nextLine();
        String reversed="";
        for(int i=str.length()-1; i>=0; i--){
            reversed=reversed+str.charAt(i);
        }
        if(str.equals(reversed)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}