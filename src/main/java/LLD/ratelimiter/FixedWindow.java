package LLD.ratelimiter;

public class FixedWindow implements RateLimiter{
    private final long limit;
    private final long windowMillis;
    private long windowStart;
    int count;

    public FixedWindow(long limit, long windowMillis) {
        this.limit = limit;
        this.windowMillis = windowMillis;
        this.windowStart = System.currentTimeMillis();
        this.count = 0;
    }

    @Override
    public synchronized boolean allowRequest() {
        long now = System.currentTimeMillis();
        if(now-windowStart>= windowMillis)
        {
            windowStart = now;
            count = 0;
        }
        if(count<limit)
        {
            count++;
            return true;
        }
        return false;
    }
}
