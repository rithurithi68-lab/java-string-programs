import java.util.Scanner;
class CountCharacters{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string:");
        String str=sc.nextLine();
        int vowels=0; consonants=0; digits=0; spaces=0;
        str=str.toLowerCase();
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);
            if(ch==''){
                spaces++;
            }
            else if(ch>='a'&&ch<='z'){
                consonants++;
            }
            else if(ch>='0'&&ch<='9'){
                digits++;
            }
            else if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                vowels;
            }
        }
        System.out.println("vowels:"+vowels);
        System.out.println("consonants:"+consonants);
        System.out.println("digits:"+digits);
        System.out.println("spaces:"+spaces);
    }
}