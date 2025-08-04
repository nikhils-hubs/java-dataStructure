public class xlogn {
    public static int calXpown(int n, int x) {
        if (n == 0) {
            return 1;
        }
        if (x == 0) {
            return 0;
        }
       if(n % 2 == 0){
        return calXpown(n/2, x) *calXpown(n/2, x);
       }
       else{
        return calXpown(n/2, x) * calXpown(n/2, x) * x;
       }
    }

    public static void main(String[] args) {
        int printxpown = calXpown(5, 2);
        System.out.println(printxpown);

    }
}
