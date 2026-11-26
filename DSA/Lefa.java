import java.util.*;


public class Lefa{
    public static class Pair{
        int node;
        boolean cat;
        Pair(int node,boolean cat){
            this.node = node;
            this.cat = cat;
        }
    }
    static int ans = 0;
    static int m;
    static ArrayList<ArrayList<Pair>> arr = new ArrayList<>();
     static int[] cats;
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        for(int i = 0 ; i <n+1 ; i++){
            arr.add(new ArrayList<>());
        }

        cats = new int[n+1];
        for(int j = 1; j <= n; j++){
            cats[j] = sc.nextInt();
        }

        int j = 0;
       
        while(j++ < n-1){
            int parent = sc.nextInt();
           int child = sc.nextInt();    
             boolean value = cats[child] == 1 ? true:false;
          arr.get(parent).add(new Pair(child,value));
        }

        dfs(1,0);

        System.out.println(ans);
        
    }
    public static void dfs(int node,int catsconse){


        if(cats[node] == 1) catsconse++;
        else catsconse=0;

        if(catsconse > m) return; // cannot go ahead
        if(arr.get(node).size() == 0) ans++; // reached the child

        for(int i = 0 ; i < arr.get(node).size() ; i++){
            int child = arr.get(node).get(i).node;

            dfs(child,catsconse);
        }

        

        
        
    }
}