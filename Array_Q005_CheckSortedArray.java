public class Array_Q005_CheckSortedArray{
    public static void main(String[] args){
                int a[]={1, 2, 2, 9, 6};
        boolean  res=help(a);
        System.out.println(res);
    }
    public static boolean help(int a[]){
        int count=0;
        for(int i = 1;i<a.length;i++){
            if(a[i]<a[i-1]){
                
                return false;
            }
            
        }
      return true;
    }
}