class Node {
    private int value;
    private Node next;

    public Node(int value){
        this.value = value;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public Node getNext() {
        return this.next;
    }

    public int getValue() {
        return this.value;
    }
}

class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    public LinkedList() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    private Node searchNode(int index) {
        if (index < 0 || index >= size){
            return null;
        }

        Node curr = this.head;
        for (int i = 0; i < index; i++){
            curr = curr.getNext();
        }

        return curr;
    }

    public int get(int index) {
        Node curr = this.searchNode(index);
        
        return (curr == null) ? -1 : curr.getValue();
    }

    public void insertHead(int val) {
        Node new_head = new Node(val);
        new_head.setNext(this.head);
        this.head = new_head;
        
        if (this.tail == null) {
            this.tail = new_head;
        }
        
        this.size++;
    }

    public void insertTail(int val) {
        Node new_tail = new Node(val);

        if (this.tail == null) {
            this.head = new_tail;
            this.tail = new_tail;
        } else {
            this.tail.setNext(new_tail);
            this.tail = new_tail;
        }
        this.size++;
    }

    public boolean remove(int index) {
        if (index < 0 || index >= size) {
            return false;
        }
        
        if (index == 0) {
            this.head = head.getNext();
            
            if (this.head == null){
                this.tail = null;
            }
        } else {
            Node prev = this.searchNode(index-1);
            Node target = prev.getNext();
            prev.setNext(target.getNext());

            if (target == this.tail){
                this.tail = prev;
            }
        }
        size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> values = new ArrayList<Integer>();
        Node curr = this.head;
        while (curr != null) {
            values.add(curr.getValue());
            curr = curr.getNext();
        }

        return values;
    }
}
