public class linkedList {

    Node head; // head of the list

    private int size;

     linkedList() {
        this.size = 0;
    }

    
    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    public void addFirst(String data) {
        Node newnode = new Node(data);
        
        if (head == null) {
            head = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
    }

    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    public void printList() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        head = head.next;
    }

    public void deletelast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        if (head.next == null) {
            head = null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next;
        while(lastNode.next != null){
            secondLast = secondLast.next;
            lastNode = lastNode.next;
        }
        secondLast.next = null;
    }
    public int getSize(){
        return size;
    }

    public void reverseIterate(){
        if(head == null||head.next == null){
            return;
        }
        Node previousNode = head;
        Node currentNode = head.next;
        while(currentNode!= null){
            Node nextNode = currentNode.next;
            currentNode.next = previousNode;

            previousNode = currentNode;
            currentNode = nextNode;
        }
        head.next = null;
        head = previousNode;
    }

    public static void main(String[] args) {
        linkedList list = new linkedList();
    
        //add elements
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("this");
        list.addLast("list");
        list.printList();

        //DeleteFirst
        list.deleteFirst();
        list.printList();

        //delete Last
        list.deletelast();
        list.printList();
        
        //get size
        System.out.println(list.getSize());

        //add first compelete
        list.addFirst("This");
        list.printList();
        System.out.println(list.getSize());

        //
        list.addLast("list");
        list.printList();
        System.out.println(list.getSize());

        list.reverseIterate();
        list.printList();
        System.out.println(list.getSize());


        

    }
}
