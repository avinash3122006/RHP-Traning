import java.util.*;
public class ChalkBoardMedian {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int X=sc.nextInt();
        int Q=sc.nextInt();
        PriorityQueue<Integer> maxheap=new PriorityQueue<>((a,b)-> Integer.compare(b,a));
        PriorityQueue<Integer> minheap=new PriorityQueue<>();
        maxheap.offer(X);
        while(Q-->0){
            int n1=sc.nextInt();
            int n2=sc.nextInt();
            maxheap.offer(n1);
            maxheap.offer(n2);
            minheap.offer(maxheap.poll());
            minheap.offer(maxheap.poll());
            maxheap.offer(minheap.poll());
            System.out.println(maxheap.peek());
        }
    } 
}
