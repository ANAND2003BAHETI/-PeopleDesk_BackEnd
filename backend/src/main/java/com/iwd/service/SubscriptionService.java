package com.iwd.service;

import com.iwd.domain.PlanType;
import com.iwd.model.Subscription;
import com.iwd.model.User;

public interface SubscriptionService {
    Subscription createSubscription(User user);
    Subscription getUserSubscription(Long userId) throws Exception;
    Subscription upgradeSubscription(Long userId, PlanType planType);

    boolean isValid(Subscription subscription);
}
