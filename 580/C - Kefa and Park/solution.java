import java.util.*;
public class CKefaAndPark{
    static int[] ans=new int[1];
 
    public static void dfs(int node,int cat,int m,int[] vis,ArrayList<ArrayList<Integer>> adj,int[] has_cat){
        vis[node]=1;
        if(has_cat[node-1]==1) cat++;
        else cat=0;
 
        if(cat>m) return;
 
        int cnt=0;
        for(int a:adj.get(node)){
            if(vis[a]==0){
                cnt++;
                dfs(a,cat,m,vis,adj,has_cat);
            }
        }
        if(cnt==0) ans[0]++;
    }
 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
 
        int[] has_cat=new int[n];
        for(int i=0;i<n;i++){
            has_cat[i]=sc.nextInt();
        }
 
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
 
        for(int i=0;i<n-1;i++){
            int x=sc.nextInt();
            int y=sc.nextInt();
            adj.get(x).add(y);
            adj.get(y).add(x);
        }
 
        int[] vis=new int[n+1];
        dfs(1,0,m,vis,adj,has_cat);
        System.out.println(ans[0]);
    }
}