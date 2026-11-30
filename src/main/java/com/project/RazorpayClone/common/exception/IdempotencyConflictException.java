package com.project.RazorpayClone.common.exception;

import com.project.RazorpayClone.common.utility.RandomUtill;

public class IdempotencyConflictException extends RuntimeException {
    public IdempotencyConflictException(String message) {
        super(message);
    }
}
