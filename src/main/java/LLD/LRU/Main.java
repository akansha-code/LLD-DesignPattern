package LLD.LRU;

public class Main {
    public static void main(String[] args) {
        LruCache<Integer,Integer> cache = new LruCache<>(10L, 2);
        cache.put(1,1,1);
        cache.put(2,2);
        cache.get(1);
        cache.put(3,3,10);
        cache.get(1);
        cache.put(4,4,10);
        System.out.println(cache.get(1));
        System.out.println(cache.get(3));

        System.out.println(cache.get(1));

        System.out.println(cache.get(1));

        System.out.println(cache.get(1));

        System.out.println(cache.get(1));
        System.out.println(cache.get(1));
        System.out.println(cache.get(1));
        System.out.println(cache.get(1));
        System.out.println(cache.get(1));
        System.out.println(cache.get(1));


    }
}
