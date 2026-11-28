class LRUCache {

    int capacity;
    Node head;
    Node tail;
    HashMap<Integer,Node> map;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
        map=new HashMap<>();
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        else{
            Node node=map.get(key);
            remove(node);
            addToFront(node);
            return node.value;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            remove(node);
        }
            Node newNode=new Node(key,value);
            map.put(key,newNode);
            addToFront(newNode);

        if(map.size()>this.capacity){
           Node lru=tail.prev;
           remove(lru);
           map.remove(lru.key);
        }
    }

    public void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    public void addToFront(Node node){
        node.next=head.next;
        head.next.prev=node;
        node.prev=head;
        head.next=node;
    }



}

class Node{
    int key;
    int value;
    Node prev;
    Node next;
    Node(int key,int value){
        this.key=key;
        this.value=value;
    }
}


/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */