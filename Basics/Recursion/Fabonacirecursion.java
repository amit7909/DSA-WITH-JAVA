public class Fabonacirecursion {
    public static void main(String[] args) {
        int count =5;
        for(int i =0;i<count;i++){
            System.out.println(fabonaci(i) + " ,");
        }  
    }
    public static int fabonaci(int n){
        if(n<=1)
        return;
    }
    return fabonaci(n - 1)+fabonaci(n - 2); 
}
