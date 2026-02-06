package androidx.test.internal.util;

public class ReflectionUtil$ReflectionException extends Exception {
    public ReflectionUtil$ReflectionException(Exception exc) {
        super("Reflective call failed", exc);
    }
}
