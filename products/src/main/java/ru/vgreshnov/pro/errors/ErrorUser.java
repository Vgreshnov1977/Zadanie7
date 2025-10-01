package ru.vgreshnov.pro.errors;

public class ErrorUser extends RuntimeException {
    public ErrorUser(String message) {
        super(message);
    }
}
