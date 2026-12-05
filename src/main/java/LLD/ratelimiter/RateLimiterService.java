package LLD.ratelimiter;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class RateLimiterService {
    ConcurrentHashMap<String, RateLimiter> limiters = new ConcurrentHashMap<>();
    Algorithm algorithm;
    RateLimiterService(Algorithm algorithm)
    {
        this.algorithm = algorithm;
    }

    boolean allow(String userId)
    {
       return limiters.computeIfAbsent(userId, k-> RateLimiterFactory.create(algorithm)).allowRequest();
    }
}
