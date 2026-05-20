import java.util.Scanner;
class ReplaceChar{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string:");
        String str=sc.nextLine();
        String result="";
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);
            if(ch=='l'){
                result=result+'x';
            }
            else{
                result=result+ch;
            }
        }
        System.out.println("Replace character:"+result);
    }
}