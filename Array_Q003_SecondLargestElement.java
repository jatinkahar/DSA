public class java{
            public static void main(String[] args){
        int a[]={3, 7, 2, 9, 5};
        help(a);
    }
    public static void help(int a[]){
        int m=Integer.MIN_VALUE;
        int slargest=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]>m){
                slargest=m;
                m=a[i];
            }
            else if(a[i]>slargest && a[i]!=m){
                slargest=a[i];
            }
        }


        System.out.println(slargest);
    }
}