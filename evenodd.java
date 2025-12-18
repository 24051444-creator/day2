import java.util.Scanner;
 class evenodd {
    public static void main(String[] args) {
        int even=0,odd=0;
        System.out.println("enter 10 numbers");
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<10;i++){
            int n=sc.nextInt();
            if((n%2)==0)
                even++;
            else odd++;
        }
        System.out.println("total even numbers are"+even) ;
        System.out.println("total odd numbers are"+odd);

    }
}