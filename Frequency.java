import java.util.Arrays;
public class Frequency{
    public static void main(String[] args) {
        int arr[]={4,5,6,1,1,1,2,3,4,5,6,8};
        Arrays.sort(arr);
        int count=1;
        
        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                count++;
                            }
            else{
                System.out.println(arr[i-1]+"-->"+count);
                count=1;
            }
        }
       System.out.println(arr[arr.length-1]+"-->"+count); 


    }
}