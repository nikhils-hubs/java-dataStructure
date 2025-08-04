
import java.util.ArrayList;
import java.util.Collections;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(0, 9);
        Collections.sort(list);
    
        
        System.out.println(list);
        for(int i=0; i<list.size();i++){
            System.out.println(list.get(i));
        }

    }
}
