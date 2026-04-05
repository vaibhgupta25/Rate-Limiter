package ratelimiter;

import model.RateLimitConfig;
import model.User;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class SlidingWindowRateLimiter implements RateLimiter{
    int windowSizeInSec;
    int maxRequest;
    Map<User, Deque<Long>> reqLog = new ConcurrentHashMap<>();

    public SlidingWindowRateLimiter(RateLimitConfig config) {
        windowSizeInSec = config.getWindowInSeconds();
        maxRequest = config.getMaxRequests();
    }
    @Override
    public boolean allowRequest(User user) {
        AtomicBoolean allowed = new AtomicBoolean(false);

        reqLog.compute(user, (id, log) -> {
            if(log == null) log =  new ArrayDeque<>();
            long now = System.currentTimeMillis() / 1000;

            if(!log.isEmpty() && log.peekFirst() - now >= windowSizeInSec) {
                log.poll();
            }

            if(log.size() < maxRequest) {
                log.addLast(now);
                allowed.set(true);
            }
            return log;
        });
        return allowed.get();
    }
}
