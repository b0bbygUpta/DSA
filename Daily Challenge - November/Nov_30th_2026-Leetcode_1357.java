// -- Leetcode 1357 -- 
// -- Apply Discount Every n Order -- 

APPROACH I: 
  // Using Simulation 
  
class Cashier {
    private HashMap<Integer,Integer> map;
    private int n;
    private int discount;
    private int cid;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.cid=0;
        // this.map=new HashMap<>();
        map=new HashMap<Integer,Integer>();

        int i=0;
        while(i<products.length){
            map.put(products[i],prices[i]);
            i++;
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cid++;
        double ans=0;
        // int sub=0;
        for(int i=0;i<product.length;i++){
            ans+=map.get(product[i])*amount[i];
            // ans+=sub;
        }
        if(cid%n == 0){
            ans-=(ans*discount)/100;
        }

        return ans;

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */


/*
Complexity: 
    Time complexity: 
        O(P) for initialization; O(M) per getBill() call.
    Space complexity: 
    O(P) for initialization; O(1) auxiliary space per getBill() call.
*/
