public class Ascii{
    public static void main(){
        char arr[]={'a','e','i','A','u'};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" = ");
            System.out.println((int)arr[i]);
        }
        System.out.println((int)'i');
    }
}