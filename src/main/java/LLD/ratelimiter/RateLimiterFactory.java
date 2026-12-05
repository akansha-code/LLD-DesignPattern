package LLD.ratelimiter;

public class RateLimiterFactory {
    public static RateLimiter create (Algorithm algorithm)
    {
        if(algorithm == Algorithm.FIXED_WINDOW)
        {
            return new FixedWindow(3,10_000);
        }
        return new TokenBucket(1.0, 3);
    }
}
