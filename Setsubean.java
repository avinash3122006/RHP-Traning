import java.util.*;
public class Setsubean{
  public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int k=sc.nextInt();
    int beans=n;
    int years=0;
    while(beans<k){
      beans+=n+(1+years);
      years++;
    }
    System.out.println(years);
  }
}