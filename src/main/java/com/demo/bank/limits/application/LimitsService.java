package com.demo.bank.limits.application;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

/**
 * Very simple demo limit:
 * - per customer: max total amount per day (in minor units)
 */
@Service
public class LimitsService {

  private final StringRedisTemplate redis;

  // demo cap: 50,000 AED in minor units (5,000,000 fils)
  private static final long DAILY_CAP = 5_000_000L;

  public LimitsService(StringRedisTemplate redis) {
    this.redis = redis;
  }

  public boolean allow(String customerId, long amountMinor) {
    String key = "limits:daily:" + customerId;
    String currentStr = redis.opsForValue().get(key);
    long current = currentStr == null ? 0 : Long.parseLong(currentStr);

    long next = current + amountMinor;
    if (next > DAILY_CAP) {
      return false;
    }

    redis.opsForValue().set(key, Long.toString(next), Duration.ofHours(24));
    return true;
  }
}
