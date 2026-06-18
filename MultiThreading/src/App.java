
public class App {
    public static void main(String[] args) throws Exception {
        ConcurrentHashMap<Integer,Integer> hashMap = new ConcurrentHashMap<>(10, 2);
        hashMap.put(1,10);
        System.out.println(hashMap.getVal(1));
        hashMap.put(2, 20);
        System.out.println(hashMap.getVal(2));
        hashMap.put(3, 30);
        hashMap.put(4, 40);
        System.out.println(hashMap.getVal(4));

        hashMap.put(2, 200);
        System.out.println(hashMap.getVal(2));
    }
}
