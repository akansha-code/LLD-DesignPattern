package LLD.ratelimiter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        RateLimiterService service = new RateLimiterService(Algorithm.FIXED_WINDOW);
        for(int i=0; i<5; i++) {
            //Thread.sleep(1000);
            System.out.println(service.allow("Ashu"));
        }
    }
}
