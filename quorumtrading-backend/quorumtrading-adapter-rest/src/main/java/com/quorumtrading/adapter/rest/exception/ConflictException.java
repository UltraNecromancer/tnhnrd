// free signals: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.adapter.rest.exception;

/**
 * Exception thrown when an operation conflicts with current state.
 */
public class ConflictException extends ApiException {

    public ConflictException(String message) {
        super(message, 409);
    }
}
