import java.util.*;
public class MatchUps {
  public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    List<int[]>matchset=new ArrayList<>();
    for(int i=0;i<m;i++){
      int a=sc.nextInt();
      int b=sc.nextInt();
      matchset.add(new int[]{a,b});
      matchset.add(new int[]{b,a});
    }
    System.out.println(matchset.size()/2);
  }
}

