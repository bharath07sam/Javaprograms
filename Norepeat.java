public class Norepeat{
    public static void main(String[] args) {
       
        int arr[]={1,2,3,4,1,2,7,8,7};
        for(int i=0;i<arr.length;i++){
              boolean flag=true;
            
            for(int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                flag=false;
                break;
                
 }
            
            }
            if(flag){
                System.out.print(arr[i]+" ");
            }
        }
    }
}