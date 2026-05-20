import java.util.Scanner;
class UppertoLower{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string:");
        String str=sc.nextLine();
        String result="";
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);
            if(ch>='A'&&ch<='Z'){
                result=result+(char)(ch+32);
            }
            else{
                result=result+ch;
            }
        }
        System.out.println("New lowercase:"+result);
    }
}