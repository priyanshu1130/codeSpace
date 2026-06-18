import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConcurrentHashMap<k,v> {
    public class Node<k,v> {
        k key;
        v val;
        Node next;

        public Node(K key, V val, Node head) {
            this.key = key;
            this.val = val;
            this.next = head;
        }
        
    }
    int cap;
    int concurrency;
    Node<k,v>[] buckets;
    Lock[] bucketLock;
    public ConcurrentHashMap(int cap, int concurrency) {
        this.cap = cap;
        this.concurrency = concurrency;
        this.buckets = new Node[cap];
        this.bucketLock = new ReentrantLock[concurrency];
        for(int i=0; i<concurrency; i++) {
            bucketLock[i] = new ReentrantLock();
        }
    }

    public int getBucketIndex(k key) {
        return Math.abs(key.hashCode()%cap);
    }

    public Lock getLock(int bucketIndex) {
        return bucketLock[bucketIndex%concurrency];
    }

    public void put(k key, v val) {
        int bucketIndex = getBucketIndex(key);
        Lock lock = getLock(bucketIndex);
        lock.lock();
        try {
            Node<k,v> head = buckets[bucketIndex];
            Node<k,v> temp = head;
            while(temp != null) {
                if(temp.key.equals(key)) {
                    temp.val = val;
                    return;
                }
                temp = temp.next;
            }
            buckets[bucketIndex] = new Node<>(key, val, head);
            
        } finally{
            lock.unlock();
        }
    }

    public v getVal(k key) {
        int bucketIndex = getBucketIndex(key);
        Lock lock = getLock(bucketIndex);
        lock.lock();
        try {
            Node<k,v> temp = buckets[bucketIndex];
            while(temp != null) {
                if(temp.key.equals(key)) {
                    return temp.val;
                }
                temp = temp.next;
            }
            return null; 
        } finally{
            lock.unlock();
        }
    }
    
}
