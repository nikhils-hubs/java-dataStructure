public class xpown {
    public static int calXpown(int n ,int x){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
        int xpown = calXpown(n-1, x);
        int xpown1 = x * xpown;
        return xpown1;
    }
    public static void main(String[] args) {
        int printxpown = calXpown(5, 2);
        System.out.println(printxpown);

    }
}
