package LLD.ratelimiter;

public class TokenBucket implements RateLimiter{
    private final long capacity;
    private long lastRefill = System.currentTimeMillis();

    private final double tokensPerSecond;
    private double token;


    public TokenBucket(double tokensPerSecond, long capacity) {
        this.token = capacity;
        this.tokensPerSecond = tokensPerSecond;
        this.capacity = capacity;
    }


    @Override
    public synchronized boolean allowRequest() {
        refill();
        if(token>=1)
        {
            token--;
            return true;
        }
        return false;
    }

    public void refill()
    {
        long now = System.currentTimeMillis();
        double tokensToRefill = (now-lastRefill)/1000.0*tokensPerSecond;
        token =  Math.min(capacity, token+tokensToRefill);
        lastRefill = now;

    }
}
