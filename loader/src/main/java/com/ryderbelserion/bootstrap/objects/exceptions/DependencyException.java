package com.ryderbelserion.bootstrap.objects.exceptions;

public class DependencyException extends IllegalStateException {

    public DependencyException(final String message, final Exception exception) {
        super(message, exception);
    }

    public DependencyException(final String message) {
        super(message);
    }
}