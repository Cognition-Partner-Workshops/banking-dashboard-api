package com.banking.dashboard.exception;

public class RefreshInProgressException extends RuntimeException {

    public RefreshInProgressException() {
        super("A materialized view refresh is already in progress");
    }
}
