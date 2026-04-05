package factory;

import Enums.RateLimiterType;
import model.RateLimitConfig;
import ratelimiter.FixedWindowRateLimiter;
import ratelimiter.RateLimiter;
import ratelimiter.SlidingWindowRateLimiter;
import ratelimiter.TokenBucketRateLimiter;

public class RateLimiterFactory {
    public RateLimiter createRateLimiter(RateLimiterType rateLimiterType, RateLimitConfig config) {
        return switch (rateLimiterType) {
            case FIXED_WINDOW -> new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW -> new SlidingWindowRateLimiter(config);
            case TOKEN_BUCKET ->  new TokenBucketRateLimiter(config);
        };
    }
}
