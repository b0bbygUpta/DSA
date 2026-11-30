// -- Leetcode 2076 -- 
// -- Process Restricted Friend Requests -- 

APPROACH I: 
  // Using 
  
class dsu{
    int[] roots;
    int[] ranks;
    BitSet[] restrictions;
    BitSet[] elements;

    public dsu(int n, int[][] res){
        roots=new int[n];
        ranks=new int[n];
        restrictions=new BitSet[n];
        elements=new BitSet[n];

        for(int i=0;i<n;i++){
            roots[i]=i;
            ranks[i]=1;
            elements[i]=new BitSet(n);
            elements[i].set(i);
            restrictions[i]=new BitSet(n);
        }
        for(int i=0;i<res.length;i++){
            int ii=res[i][0], j=res[i][1];
            restrictions[ii].set(j);
            restrictions[j].set(ii);
        }
    }

    public int find(int i){
        if(this.roots[i] != i){
            this.roots[i] = this.find(this.roots[i]);
        }
        return this.roots[i];
    }

    public boolean join(int i, int j){
        int ri=find(i), rj=find(j);

        if(ri == rj) return true;
        if(this.restrictions[ri].intersects(this.elements[rj])) return false;
        if(this.restrictions[rj].intersects(this.elements[ri])) return false;

        if(this.ranks[ri] < this.ranks[rj]){
            int temp=ri;
            ri=rj;
            rj=temp;
        }

        this.roots[rj]=ri;
        this.ranks[ri]+=this.ranks[rj];
        this.restrictions[ri].or(this.restrictions[rj]);
        this.elements[ri].or(this.elements[rj]);
        
        return true;
    }
}

class Solution {

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] res=new boolean[requests.length];
        dsu dsu=new dsu(n, restrictions);
        for(int i=0;i<requests.length;i++){
            res[i]=dsu.join(requests[i][0], requests[i][1]);
        }
        return res;

    }
}

/*
Complexity:
  Time complexity:
      O(n2/64+R+Qn/64)​
  Space complexity: 
      O(n2)​
*/

APPROACH II: 
    // Using Union Find 
  class Solution {

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int[] req = requests[i];
            int x = uf.findset(req[0]),
                y = uf.findset(req[1]);
            if (x != y) {
                boolean check = true;
                for (int[] res : restrictions) {
                    int u = uf.findset(res[0]),
                        v = uf.findset(res[1]);
                    if ((x == u && y == v) || (x == v && y == u)) {
                        check = false;
                        break;
                    }
                }
                if (check) {
                    ans[i] = true;
                    uf.unite(x, y);
                } else {
                    ans[i] = false;
                }
            } else {
                ans[i] = true;
            }
        }
        return ans;
    }

    // Union-find template
    class UnionFind {

        int[] parent;
        int[] size;
        int n;
        int setCount;

        public UnionFind(int _n) {
            n = _n;
            setCount = _n;
            parent = new int[n];
            size = new int[n];
            Arrays.fill(size, 1);
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int findset(int x) {
            if (parent[x] != x) {
                parent[x] = findset(parent[x]);
            }
            return parent[x];
        }

        public boolean unite(int x, int y) {
            x = findset(x);
            y = findset(y);
            if (x == y) {
                return false;
            }
            if (size[x] < size[y]) {
                int temp = x;
                x = y;
                y = temp;
            }
            parent[y] = x;
            size[x] += size[y];
            setCount--;
            return true;
        }

        public boolean connected(int x, int y) {
            x = findset(x);
            y = findset(y);
            return x == y;
        }
    }
}

/* 
Complexity:
 Let n be the number of people, m be the length of restrictions, q be the length of requests, and α(⋅) be the inverse Ackermann function, 
 which represents the amortized time complexity of a union-find operation with path compression and union by rank.
  
    Time complexity: 
        O(n+q⋅m⋅α(n)).

    Space complexity:
        O(n).
*/
