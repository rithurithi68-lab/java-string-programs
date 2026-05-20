import java.util.Scanner;
class StringRotation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first string:");
        String s1=sc.nextLine();
        System.out.println("enter a second string:");
        String s2=sc.nextLine();
        if(s1.length()==s2.length()&&(s1+s1).contains (s2)){
            System.out.println("rotation");
        }
        else{
            System.out.println("no rotation");
        }
    }
}