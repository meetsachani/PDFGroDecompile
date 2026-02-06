package org.junit.runners.model;

import java.util.List;

public class InvalidTestClassError extends InitializationError {
    private static final long serialVersionUID = 1;
    private final String message;

    public InvalidTestClassError(Class<?> cls, List<Throwable> list) {
        super(list);
        this.message = createMessage(cls, list);
    }

    private static String createMessage(Class<?> cls, List<Throwable> list) {
        StringBuilder sb = new StringBuilder();
        String name = cls.getName();
        sb.append("Invalid test class '" + name + "':");
        int i = 1;
        for (Throwable message2 : list) {
            sb.append("\n  " + i + ". " + message2.getMessage());
            i++;
        }
        return sb.toString();
    }

    public String getMessage() {
        return this.message;
    }
}
