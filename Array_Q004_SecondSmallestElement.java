public class Array_Q004_SecondSmallestElement{
            public static void main(String[] args){
        int a[]={3, 7, 2, 9, 5};
        help(a);
    }
    public static void help(int a[]){
        int m=Integer.MAX_VALUE;
        int smin=Integer.MAX_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]<m){
                smin=m;
                m=a[i];
            }
            else if(a[i]<smin && a[i]!=m){
                smin=a[i];
            }
        }


        System.out.println(smin);
    }
}