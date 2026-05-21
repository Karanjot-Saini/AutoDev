package com.project.AutoDev.service;

import com.project.AutoDev.dto.subscription.CheckOutRequest;
import com.project.AutoDev.dto.subscription.CheckoutResponse;
import com.project.AutoDev.dto.subscription.PortalResponse;
import com.project.AutoDev.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckOutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
