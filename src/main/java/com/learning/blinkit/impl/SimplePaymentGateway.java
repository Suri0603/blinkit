package com.learning.blinkit.impl;

import com.learning.blinkit.spi.PaymentGateway;

public class SimplePaymentGateway implements PaymentGateway {
    @Override
    public boolean charge(String userId, double amount) {
        // Always succeed in demo
        System.out.println("[Payment] charging " + userId + " amount=" + amount);
        return true;
    }
}
