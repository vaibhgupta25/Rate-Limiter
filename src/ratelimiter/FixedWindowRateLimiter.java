package ratelimiter;

import model.RateLimitConfig;
import model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class FixedWindowRateLimiter implements RateLimiter{
    int windowSizeInSec;
    int maxRequest;

    Map<User, Integer> userRequestCount = new ConcurrentHashMap<>();
    Map<User, Long> windowStart = new HashMap<>();

    public FixedWindowRateLimiter(RateLimitConfig config) {
        windowSizeInSec = config.getWindowInSeconds();
        maxRequest = config.getMaxRequests();
    }
    @Override
    public boolean allowRequest(User user) {
        AtomicBoolean allow = new AtomicBoolean(false);
        long currRequestWindow = (System.currentTimeMillis() / (windowSizeInSec * 1000L));

        userRequestCount.compute(user, (id, count) -> {
            Long lastReqestWindow = windowStart.get(id);

            if(lastReqestWindow == null || lastReqestWindow != currRequestWindow) {
                windowStart.put(id, currRequestWindow);
                allow.set(true);
                return 1;
            }

//            windowStart.put(id, )
            if(count == null) {
                count = 0;
            }

            if(count < maxRequest) {
                count++;
                allow.set(true);
            }
            return count;
        });

        return allow.get();
    }
}
