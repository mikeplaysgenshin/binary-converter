import java.util.Scanner;
import java.util.HashMap;
public class Main {
  public static void main(String[]args){
    Scanner scanner = new Scanner(System.in);
    int run=1;
    int mode=0;
    while(run==1){
    System.out.println("1.convert from decimal to binary\n2.convert from binary to decimal\n else:exit");
      mode=scanner.nextInt();
      scanner.nextLine();
      if(mode==1){
        String num="";
        System.out.println("enter a number in decimal");//positve only
        int n=scanner.nextInt();
        scanner.nextLine();
        int twop=1073741824;
                 while(n>0){
                   if(n>=twop){
                     System.out.print(1);
                     num+="1";
                     n-=twop;
                   }else{
                     System.out.print(0);
                     num+="0";
                   }
                   twop/=2;
                 }
                 int decnum=Integer.parseInt(num);
                  System.out.println();
                 }else if(mode==2){
                   System.out.println("enter a number in binary");//positve only
    int n = scanner.nextInt();
    
    int result=0;
    int[] digits = new int[String.valueOf(n).length()];
    int j=0;
    while (n > 0) {
        int digit = n % 10;
        digits[j]=digit;
        n = n / 10;
      j++;
    }
    for(int i=0;i<digits.length;i++){
      result+=digits[i]*Math.pow(2,i);
    }
    System.out.println(result);
      }else{
        run=0;
      }
    }
    System.out.println("end of program");
    }
   }
