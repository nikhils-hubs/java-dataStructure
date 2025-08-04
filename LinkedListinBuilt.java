import java.util.*;
public class LinkedListinBuilt {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("This");
        list.addLast("list");

        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i) + "-> ");
        }
        System.out.println("Null");
        list.remove(1);
        System.out.println(list);

    }
}
