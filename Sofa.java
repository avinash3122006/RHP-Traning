import java.util.*;
public class Sofa {
    int fsr,fsc,ssr,ssc;
    char dir;
    int moves;
    public Sofa(int fsr,int fsc,int ssr,int ssc,char dir,int moves){
        this.fsr=fsr;
        this.fsc=fsc;
        this.ssr=ssr;
        this.ssc=ssc;
        this.dir=dir;
        this.moves=moves;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Sofa s=null;
        int m=sc.nextInt();
        int n=sc.nextInt();
        char [][] arr= new char[m][n];
        int fsr=-1,fsc=-1,ssr=-1,ssc=-1;
        int tsr=-1,tsc=-1,ttr=-1,ttc=-1;
        int countsofa=0;
        int counttarget=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.next().charAt(0);
                if(arr[i][j]=='s'){
                    if(countsofa==0){
                        fsr=i;
                        fsc=j;
                    }else{
                        ssr=i;
                        ssc=j;
                    }
                    countsofa++;
                }else if(arr[i][j]=='S'){
                    if(counttarget==0){
                        tsr=i;
                        tsc=j;
                    }else{
                        ttr=i;
                        ttc=j;
                    }
                    counttarget++;
                }
            }
        }
        char startdir;
        if(fsr==ssr){
            startdir='H';
        }else{
            startdir='V';
        }
        char targetdir;
        if(tsr==ttr){
            targetdir='H';
        }else{
            targetdir='V';
        }
        s= new Sofa(fsr, fsc, ssr, ssc, startdir, 0);
        Queue<Sofa>q=new LinkedList<>();
        q.add(s);
        int d=startdir=='H'?0:1;
        boolean[][][]visited=new boolean[m][n][2];
        int sr=Math.min(fsr,ssr);
        int stc=Math.min(fsc,ssc);
        visited[sr][stc][d]=true;
        while(!q.isEmpty()){
            Sofa cur=q.poll();
            int r1=cur.fsr;
            int c1=cur.fsc;
            int r2=cur.ssr;
            int c2=cur.ssc;
            char dir=cur.dir;
            if((r1==tsr && c1==tsc && r2==ttr && c2==ttc)||
                (r2==tsr && c2==tsc && r1==ttr && c1==ttc)
            ){
                if(dir==targetdir){
                    System.out.println(cur.moves);
                    sc.close();
                    return;
                }
            }
            if(dir=='H'){
                int r=r1;
                int c=Math.min(c1,c2);
                //move left
                if(c-1 >=0 && arr[r][c-1]!='H'){
                    addstate(q,visited,r,c-1,r,c,'H',cur.moves+1);
                }
                //move right
                if(c+2<n && arr[r][c+2]!='H'){
                    addstate(q,visited,r,c+1,r,c+2,'H',cur.moves+1);
                }
                //move top
                if(r-1>=0 && arr[r-1][c]!='H' && arr[r-1][c+1]!='H'){
                    addstate(q,visited,r-1,c,r-1,c+1,'H',cur.moves+1);
                }
                //move down
                if(r+1<m && arr[r+1][c]!='H' && arr[r+1][c+1]!='H'){
                    addstate(q,visited,r+1,c,r+1,c+1,'H',cur.moves+1);
                }
                //rotate and move up
                if(r-1>=0 && arr[r-1][c]!='H' && arr[r-1][c+1]!='H'){
                    addstate(q,visited,r-1,c,r,c,'V',cur.moves+1);
                    addstate(q,visited,r-1,c+1,r,c+1,'V',cur.moves+1);

                }
                //rotate and move down
                if(r+1<m && arr[r+1][c]!='H' && arr[r+1][c+1]!='H'){
                    addstate(q,visited,r,c,r+1,c,'V',cur.moves+1);
                    addstate(q,visited,r,c+1,r+1,c+1,'V',cur.moves+1);
                }
            }
            else{
                int r=Math.min(r1,r2);
                int c=c1;
                //move top
                if(r-1>=0 && arr[r-1][c]!='H'){
                    addstate(q,visited,r-1,c,r,c,'V',cur.moves+1);
                }
                //move down
                if(r+2<m && arr[r+2][c]!='H'){
                    addstate(q,visited,r+1,c,r+2,c,'V',cur.moves+1);
                }
                //move left
                if(c-1>=0 && arr[r][c-1]!='H' && arr[r+1][c-1]!='H'){
                    addstate(q,visited,r,c-1,r+1,c-1,'V',cur.moves+1);
                }
                //move right
                if(c+1<n && arr[r][c+1]!='H' && arr[r+1][c+1]!='H'){
                    addstate(q,visited,r,c+1,r+1,c+1,'V',cur.moves+1);
                }
                //rotate left
                if(c-1>=0 && arr[r][c-1]!='H' && arr[r+1][c-1]!='H'){
                    addstate(q,visited,r,c-1,r,c,'H',cur.moves+1);
                    addstate(q,visited,r+1,c-1,r+1,c,'H',cur.moves+1);
                }
                //rotate right
                if(c+1<n && arr[r][c+1]!='H' && arr[r+1][c+1]!='H'){
                    addstate(q,visited,r,c,r,c+1,'H',cur.moves+1);
                    addstate(q,visited,r+1,c,r+1,c+1,'H',cur.moves+1);
                }
            }
        }
        System.out.println("Impossible");
        sc.close();


    }
    public static void addstate(Queue<Sofa>q,boolean[][][] visited,int r1,int c1,int r2,int c2,char dir,int moves){
        int r=Math.min(r1,r2);
        int c=Math.min(c1,c2);
        int d=dir=='H'?0:1;
        if(!visited[r][c][d]){
            visited[r][c][d]=true;
            q.offer(
                new Sofa(r1, c1, r2, c2, dir, moves)
            );
        }
    }
}
