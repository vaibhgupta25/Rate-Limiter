package ratelimiter;

import model.User;

public interface RateLimiter {
    boolean allowRequest(User user);
}
