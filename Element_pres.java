
import java.util.Scanner;

public class Element_pres{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int pos=-1;
        int arr[]={1,56,778,89,21};
        System.out.println("Enter the number to search:");
        int n=sc.nextInt();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==n){
                pos=i;
                break;
            }
            
        }
        System.out.println(pos);
    }
}