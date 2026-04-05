package ratelimiter;

import model.RateLimitConfig;
import model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class TokenBucketRateLimiter implements RateLimiter{

    int windowSizeInSec;
    int maxRequest;

    Map<User, Integer> userToken = new ConcurrentHashMap<>();
    Map<User, Long>userLastRefill = new HashMap<>();

    public TokenBucketRateLimiter(RateLimitConfig config) {
        windowSizeInSec = config.getWindowInSeconds();
        maxRequest = config.getMaxRequests();
    }

    @Override
    public boolean allowRequest(User user) {
        long now = System.currentTimeMillis() / 1000;
        AtomicBoolean allowed = new AtomicBoolean(false);


        userToken.compute(user, (id, availableToken) -> {
            int token = refill(id, now);
            if(token > 0) {
                allowed.set(true);
                token--;
            } else token = 0;

            return token;
        });


        return allowed.get();
    }

    int refill(User user, long now) {

        double refillRate = (double) windowSizeInSec / maxRequest;

        int currentToken = userToken.getOrDefault(user, maxRequest);
        long lastRefill = userLastRefill.get(user);
        int refillToken = (int)((now - lastRefill) / refillRate);

        currentToken = Math.min(maxRequest, currentToken + refillToken);

        if(refillToken > 0) {
            userLastRefill.put(user, now);
        }

        return currentToken;

    }
}
