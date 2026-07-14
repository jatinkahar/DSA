public class Array_Q002_SmallestElement{
        public static void main(String[] args){
        int a[]={3, 7, 2, 9, 5};
        help(a);
    }
    public static void help(int a[]){
        int m=Integer.MAX_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]<m){
                m=a[i];
            }
        }
        System.out.println(m);
    }
}