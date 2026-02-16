import java.util.*;

class Password{
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
String password="Vid@123";
do{
    System.out.println("Enter the password:");
    String word=sc.nextLine();
    if(password.equals(word)){
        System.out.println("Access Granted");
        break;
    }
}while(true);
}
}