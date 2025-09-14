package com.learning.blinkit.spi;

public interface PaymentGateway {
    boolean charge(String userId, double amount);
}
