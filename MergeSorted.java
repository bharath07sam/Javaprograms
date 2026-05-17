public class MergeSorted{
    public static void main(String[] args) {
        int a[]={1,5,6};
        int b[]={3,4,5,7};
        int result[]=new int[a.length+b.length];
        int i=0,j=0,k=0;
        while(i<a.length&& j<b.length){
            if(a[i]<b[j]){
                result[k]=a[i];
                k++;
                i++;
            }
           
            else{
                result[k]=b[j];
                k++;
                j++;
            }
        }
        while(i<a.length){
            result[k]=a[i];
            k++;
            i++;
        }
        while(j<b.length){
            result[k]=b[j];
            k++;
            j++;
        }
        for(int m=0;m<result.length;m++){
            System.out.print(result[m]+" ");
        }

        
    }
}