package Service;

import Enums.RateLimiterType;
import Enums.UserType;
import factory.RateLimiterFactory;
import model.RateLimitConfig;
import model.User;
import ratelimiter.RateLimiter;

import java.util.HashMap;
import java.util.Map;

public class RateLimiterService {
    Map<UserType, RateLimiter> limiterTypeMap= new HashMap<>();
    RateLimiterFactory rateLimiterFactory = new RateLimiterFactory();

    public RateLimiterService() {
        limiterTypeMap.put(
                UserType.SILVER,
                rateLimiterFactory.createRateLimiter(
                        RateLimiterType.FIXED_WINDOW,
                        new RateLimitConfig(2, 1)
                )
        );

        limiterTypeMap.put(
                UserType.GOLD,
                rateLimiterFactory.createRateLimiter(
                        RateLimiterType.SLIDING_WINDOW,
                        new RateLimitConfig(20, 60)
                )
        );

        limiterTypeMap.put(
                UserType.PLATINUM,
                rateLimiterFactory.createRateLimiter(
                        RateLimiterType.TOKEN_BUCKET,
                        new RateLimitConfig(30, 60)
                )
        );
    }

    public boolean allowRequest(User user) {
        return limiterTypeMap.get(user.getUserType()).allowRequest(user);
    }
}
